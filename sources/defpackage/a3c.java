package defpackage;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
public final class a3c extends mf0 {
    public Drawable H;
    public final boolean I;
    public float J;
    public float K;
    public final k3c L;

    public a3c(k3c k3cVar, Activity activity) {
        super(activity);
        this.L = k3cVar;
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
        k3c k3cVar = this.L;
        if (z) {
            Drawable drawable = this.H;
            if (!(drawable instanceof ColorDrawable) && !(drawable instanceof GradientDrawable) && !(drawable instanceof cp7)) {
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
                        int ceil = (int) Math.ceil(this.H.getIntrinsicWidth() * max * k3cVar.A1);
                        int ceil2 = (int) Math.ceil(this.H.getIntrinsicHeight() * max * k3cVar.A1);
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
        if (k3cVar.c2) {
            if (!k3cVar.c.isFinished() && k3cVar.c.computeScrollOffset()) {
                if (k3cVar.c.getStartX() < k3cVar.Y1 && k3cVar.c.getStartX() > 0) {
                    k3cVar.Z1 = k3cVar.c.getCurrX();
                }
                k3cVar.Y0();
                invalidate();
            }
            canvas.save();
            float f2 = -k3cVar.Z1;
            this.J = f2;
            canvas.translate(f2, 0.0f);
            super.onDraw(canvas);
            canvas.restore();
        } else {
            super.onDraw(canvas);
        }
        if (k3cVar.O1) {
            float f3 = k3cVar.p1;
            if (f3 > 0.0f) {
                canvas.drawColor(fp2.p(-16777216, (int) (f3 * 255.0f * k3cVar.q1)));
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        k3c k3cVar = this.L;
        aad aadVar = k3cVar.x1;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        aadVar.getClass();
        float a = aad.a(measuredWidth, measuredHeight);
        k3cVar.A1 = a;
        if (k3cVar.G1) {
            setScaleX(a);
            setScaleY(k3cVar.A1);
        }
        if (k3cVar.b == 2) {
            getMeasuredWidth();
            getMeasuredHeight();
        }
        int measuredWidth2 = getMeasuredWidth() + (getMeasuredHeight() << 16);
        if (k3cVar.d2 != measuredWidth2) {
            k3cVar.c2 = false;
            Bitmap bitmap = k3cVar.E1;
            if (bitmap != null) {
                int measuredHeight2 = (int) ((getMeasuredHeight() / k3cVar.E1.getHeight()) * bitmap.getWidth());
                if (measuredHeight2 - getMeasuredWidth() > 100) {
                    k3cVar.c2 = true;
                    k3cVar.b2 = (int) ((k3cVar.E1.getHeight() / getMeasuredHeight()) * getMeasuredWidth());
                    float measuredWidth3 = (measuredHeight2 - getMeasuredWidth()) / 2.0f;
                    k3cVar.Z1 = measuredWidth3;
                    k3cVar.a2 = measuredWidth3;
                    k3cVar.Y1 = measuredWidth3 * 2.0f;
                    u(measuredHeight2, getMeasuredHeight());
                    this.w = true;
                    k3cVar.Y0();
                }
            }
            if (!k3cVar.c2) {
                u(-1, -1);
                this.w = false;
            }
        }
        k3cVar.d2 = measuredWidth2;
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
