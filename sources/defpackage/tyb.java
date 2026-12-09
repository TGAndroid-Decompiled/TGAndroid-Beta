package defpackage;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
public final class tyb extends lf0 {
    public Drawable H;
    public final boolean I;
    public float J;
    public float K;
    public final dzb L;

    public tyb(dzb dzbVar, Activity activity) {
        super(activity);
        this.L = dzbVar;
        this.I = true;
    }

    @Override
    public Drawable getBackground() {
        return this.H;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        this.J = 0.0f;
        this.K = 0.0f;
        boolean z = this.I;
        dzb dzbVar = this.L;
        if (z) {
            Drawable drawable = this.H;
            if (!(drawable instanceof ColorDrawable) && !(drawable instanceof GradientDrawable) && !(drawable instanceof kn7)) {
                if (drawable instanceof BitmapDrawable) {
                    if (((BitmapDrawable) drawable).getTileModeX() == Shader.TileMode.REPEAT) {
                        canvas.save();
                        float f = 2.0f / bm.p;
                        canvas.scale(f, f);
                        this.H.setBounds(0, 0, (int) Math.ceil(getMeasuredWidth() / f), (int) Math.ceil(getMeasuredHeight() / f));
                        this.H.draw(canvas);
                        canvas.restore();
                    } else {
                        int measuredHeight = getMeasuredHeight();
                        float max = Math.max(getMeasuredWidth() / this.H.getIntrinsicWidth(), measuredHeight / this.H.getIntrinsicHeight());
                        int ceil = (int) Math.ceil(this.H.getIntrinsicWidth() * max * dzbVar.A1);
                        int ceil2 = (int) Math.ceil(this.H.getIntrinsicHeight() * max * dzbVar.A1);
                        int measuredWidth = (getMeasuredWidth() - ceil) / 2;
                        int i = (measuredHeight - ceil2) / 2;
                        this.K = i;
                        this.H.setBounds(measuredWidth, i, ceil + measuredWidth, ceil2 + i);
                        this.H.draw(canvas);
                    }
                }
            } else {
                drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                this.H.draw(canvas);
            }
        }
        if (dzbVar.c2) {
            if (!dzbVar.c.isFinished() && dzbVar.c.computeScrollOffset()) {
                if (dzbVar.c.getStartX() < dzbVar.Y1 && dzbVar.c.getStartX() > 0) {
                    dzbVar.Z1 = dzbVar.c.getCurrX();
                }
                dzbVar.X0();
                invalidate();
            }
            canvas.save();
            float f2 = -dzbVar.Z1;
            this.J = f2;
            canvas.translate(f2, 0.0f);
            super.onDraw(canvas);
            canvas.restore();
        } else {
            super.onDraw(canvas);
        }
        if (dzbVar.O1) {
            float f3 = dzbVar.p1;
            if (f3 > 0.0f) {
                canvas.drawColor(vo2.o(-16777216, (int) (f3 * 255.0f * dzbVar.q1)));
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        dzb dzbVar = this.L;
        w4d w4dVar = dzbVar.x1;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        w4dVar.getClass();
        float a = w4d.a(measuredWidth, measuredHeight);
        dzbVar.A1 = a;
        if (dzbVar.G1) {
            setScaleX(a);
            setScaleY(dzbVar.A1);
        }
        if (dzbVar.b == 2) {
            getMeasuredWidth();
            getMeasuredHeight();
        }
        int measuredWidth2 = getMeasuredWidth() + (getMeasuredHeight() << 16);
        if (dzbVar.d2 != measuredWidth2) {
            dzbVar.c2 = false;
            Bitmap bitmap = dzbVar.E1;
            if (bitmap != null) {
                int measuredHeight2 = (int) ((getMeasuredHeight() / dzbVar.E1.getHeight()) * bitmap.getWidth());
                if (measuredHeight2 - getMeasuredWidth() > 100) {
                    dzbVar.c2 = true;
                    dzbVar.b2 = (int) ((dzbVar.E1.getHeight() / getMeasuredHeight()) * getMeasuredWidth());
                    float measuredWidth3 = (measuredHeight2 - getMeasuredWidth()) / 2.0f;
                    dzbVar.Z1 = measuredWidth3;
                    dzbVar.a2 = measuredWidth3;
                    dzbVar.Y1 = measuredWidth3 * 2.0f;
                    u(measuredHeight2, getMeasuredHeight());
                    this.w = true;
                    dzbVar.X0();
                }
            }
            if (!dzbVar.c2) {
                u(-1, -1);
                this.w = false;
            }
        }
        dzbVar.d2 = measuredWidth2;
    }

    @Override
    public void setBackground(Drawable drawable) {
        this.H = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (this.H != drawable && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
