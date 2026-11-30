package defpackage;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
public final class dub extends de0 {
    public Drawable H;
    public final boolean I;
    public float J;
    public float K;
    public final nub L;

    public dub(nub nubVar, Activity activity) {
        super(activity);
        this.L = nubVar;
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
        nub nubVar = this.L;
        if (z) {
            Drawable drawable = this.H;
            if (!(drawable instanceof ColorDrawable) && !(drawable instanceof GradientDrawable) && !(drawable instanceof sj7)) {
                if (drawable instanceof BitmapDrawable) {
                    if (((BitmapDrawable) drawable).getTileModeX() == Shader.TileMode.REPEAT) {
                        canvas.save();
                        float f = 2.0f / hl.p;
                        canvas.scale(f, f);
                        this.H.setBounds(0, 0, (int) Math.ceil(getMeasuredWidth() / f), (int) Math.ceil(getMeasuredHeight() / f));
                        this.H.draw(canvas);
                        canvas.restore();
                    } else {
                        int measuredHeight = getMeasuredHeight();
                        float max = Math.max(getMeasuredWidth() / this.H.getIntrinsicWidth(), measuredHeight / this.H.getIntrinsicHeight());
                        int ceil = (int) Math.ceil(this.H.getIntrinsicWidth() * max * nubVar.A1);
                        int ceil2 = (int) Math.ceil(this.H.getIntrinsicHeight() * max * nubVar.A1);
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
        if (nubVar.c2) {
            if (!nubVar.c.isFinished() && nubVar.c.computeScrollOffset()) {
                if (nubVar.c.getStartX() < nubVar.Y1 && nubVar.c.getStartX() > 0) {
                    nubVar.Z1 = nubVar.c.getCurrX();
                }
                nubVar.W0();
                invalidate();
            }
            canvas.save();
            float f2 = -nubVar.Z1;
            this.J = f2;
            canvas.translate(f2, 0.0f);
            super.onDraw(canvas);
            canvas.restore();
        } else {
            super.onDraw(canvas);
        }
        if (nubVar.O1) {
            float f3 = nubVar.p1;
            if (f3 > 0.0f) {
                canvas.drawColor(fn2.o(-16777216, (int) (f3 * 255.0f * nubVar.q1)));
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        nub nubVar = this.L;
        c0d c0dVar = nubVar.x1;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        c0dVar.getClass();
        float a = c0d.a(measuredWidth, measuredHeight);
        nubVar.A1 = a;
        if (nubVar.G1) {
            setScaleX(a);
            setScaleY(nubVar.A1);
        }
        if (nubVar.b == 2) {
            getMeasuredWidth();
            getMeasuredHeight();
        }
        int measuredWidth2 = getMeasuredWidth() + (getMeasuredHeight() << 16);
        if (nubVar.d2 != measuredWidth2) {
            nubVar.c2 = false;
            Bitmap bitmap = nubVar.E1;
            if (bitmap != null) {
                int measuredHeight2 = (int) ((getMeasuredHeight() / nubVar.E1.getHeight()) * bitmap.getWidth());
                if (measuredHeight2 - getMeasuredWidth() > 100) {
                    nubVar.c2 = true;
                    nubVar.b2 = (int) ((nubVar.E1.getHeight() / getMeasuredHeight()) * getMeasuredWidth());
                    float measuredWidth3 = (measuredHeight2 - getMeasuredWidth()) / 2.0f;
                    nubVar.Z1 = measuredWidth3;
                    nubVar.a2 = measuredWidth3;
                    nubVar.Y1 = measuredWidth3 * 2.0f;
                    u(measuredHeight2, getMeasuredHeight());
                    this.w = true;
                    nubVar.W0();
                }
            }
            if (!nubVar.c2) {
                u(-1, -1);
                this.w = false;
            }
        }
        nubVar.d2 = measuredWidth2;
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
