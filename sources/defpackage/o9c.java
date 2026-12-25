package defpackage;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
public final class o9c extends yg0 {
    public Drawable K;
    public final boolean L;
    public float M;
    public float N;
    public final y9c O;

    public o9c(y9c y9cVar, Activity activity) {
        super(activity);
        this.O = y9cVar;
        this.L = true;
    }

    @Override
    public Drawable getBackground() {
        return this.K;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        this.M = 0.0f;
        this.N = 0.0f;
        boolean z = this.L;
        y9c y9cVar = this.O;
        if (z) {
            Drawable drawable = this.K;
            if (!(drawable instanceof ColorDrawable) && !(drawable instanceof GradientDrawable) && !(drawable instanceof pu7)) {
                if (drawable instanceof BitmapDrawable) {
                    if (((BitmapDrawable) drawable).getTileModeX() == Shader.TileMode.REPEAT) {
                        canvas.save();
                        float f = 2.0f / cn.p;
                        canvas.scale(f, f);
                        this.K.setBounds(0, 0, (int) Math.ceil(getMeasuredWidth() / f), (int) Math.ceil(getMeasuredHeight() / f));
                        this.K.draw(canvas);
                        canvas.restore();
                    } else {
                        int measuredHeight = getMeasuredHeight();
                        float max = Math.max(getMeasuredWidth() / this.K.getIntrinsicWidth(), measuredHeight / this.K.getIntrinsicHeight());
                        int ceil = (int) Math.ceil(this.K.getIntrinsicWidth() * max * y9cVar.D1);
                        int ceil2 = (int) Math.ceil(this.K.getIntrinsicHeight() * max * y9cVar.D1);
                        int measuredWidth = (getMeasuredWidth() - ceil) / 2;
                        int i = (measuredHeight - ceil2) / 2;
                        this.N = i;
                        this.K.setBounds(measuredWidth, i, ceil + measuredWidth, ceil2 + i);
                        this.K.draw(canvas);
                    }
                }
            } else {
                drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                this.K.draw(canvas);
            }
        }
        if (y9cVar.f2) {
            if (!y9cVar.c.isFinished() && y9cVar.c.computeScrollOffset()) {
                if (y9cVar.c.getStartX() < y9cVar.b2 && y9cVar.c.getStartX() > 0) {
                    y9cVar.c2 = y9cVar.c.getCurrX();
                }
                y9cVar.f1();
                invalidate();
            }
            canvas.save();
            float f2 = -y9cVar.c2;
            this.M = f2;
            canvas.translate(f2, 0.0f);
            super.onDraw(canvas);
            canvas.restore();
        } else {
            super.onDraw(canvas);
        }
        if (y9cVar.R1) {
            float f3 = y9cVar.s1;
            if (f3 > 0.0f) {
                canvas.drawColor(mr2.p(-16777216, (int) (f3 * 255.0f * y9cVar.t1)));
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        y9c y9cVar = this.O;
        hid hidVar = y9cVar.A1;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        hidVar.getClass();
        float a = hid.a(measuredWidth, measuredHeight);
        y9cVar.D1 = a;
        if (y9cVar.J1) {
            setScaleX(a);
            setScaleY(y9cVar.D1);
        }
        if (y9cVar.b == 2) {
            getMeasuredWidth();
            getMeasuredHeight();
        }
        int measuredWidth2 = getMeasuredWidth() + (getMeasuredHeight() << 16);
        if (y9cVar.g2 != measuredWidth2) {
            y9cVar.f2 = false;
            Bitmap bitmap = y9cVar.H1;
            if (bitmap != null) {
                int measuredHeight2 = (int) ((getMeasuredHeight() / y9cVar.H1.getHeight()) * bitmap.getWidth());
                if (measuredHeight2 - getMeasuredWidth() > 100) {
                    y9cVar.f2 = true;
                    y9cVar.e2 = (int) ((y9cVar.H1.getHeight() / getMeasuredHeight()) * getMeasuredWidth());
                    float measuredWidth3 = (measuredHeight2 - getMeasuredWidth()) / 2.0f;
                    y9cVar.c2 = measuredWidth3;
                    y9cVar.d2 = measuredWidth3;
                    y9cVar.b2 = measuredWidth3 * 2.0f;
                    u(measuredHeight2, getMeasuredHeight());
                    this.w = true;
                    y9cVar.f1();
                }
            }
            if (!y9cVar.f2) {
                u(-1, -1);
                this.w = false;
            }
        }
        y9cVar.g2 = measuredWidth2;
    }

    @Override
    public void setBackground(Drawable drawable) {
        this.K = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (this.K != drawable && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
