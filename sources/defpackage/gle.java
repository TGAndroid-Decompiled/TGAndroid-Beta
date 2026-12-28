package defpackage;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
public final class gle extends cg0 {
    public Drawable K;
    public final boolean L;
    public float M;
    public float N;
    public final ple O;

    public gle(ple pleVar, Activity activity) {
        super(activity);
        this.O = pleVar;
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
        ple pleVar = this.O;
        if (z) {
            Drawable drawable = this.K;
            if (!(drawable instanceof ColorDrawable) && !(drawable instanceof GradientDrawable) && !(drawable instanceof wn7)) {
                if (drawable instanceof BitmapDrawable) {
                    if (((BitmapDrawable) drawable).getTileModeX() == Shader.TileMode.REPEAT) {
                        canvas.save();
                        float f = 2.0f / nm.p;
                        canvas.scale(f, f);
                        this.K.setBounds(0, 0, (int) Math.ceil(getMeasuredWidth() / f), (int) Math.ceil(getMeasuredHeight() / f));
                        this.K.draw(canvas);
                        canvas.restore();
                    } else {
                        int measuredHeight = getMeasuredHeight();
                        float max = Math.max(getMeasuredWidth() / this.K.getIntrinsicWidth(), measuredHeight / this.K.getIntrinsicHeight());
                        int ceil = (int) Math.ceil(this.K.getIntrinsicWidth() * max * pleVar.D1);
                        int ceil2 = (int) Math.ceil(this.K.getIntrinsicHeight() * max * pleVar.D1);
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
        if (pleVar.f2) {
            if (!pleVar.c.isFinished() && pleVar.c.computeScrollOffset()) {
                if (pleVar.c.getStartX() < pleVar.b2 && pleVar.c.getStartX() > 0) {
                    pleVar.c2 = pleVar.c.getCurrX();
                }
                pleVar.f1();
                invalidate();
            }
            canvas.save();
            float f2 = -pleVar.c2;
            this.M = f2;
            canvas.translate(f2, 0.0f);
            super.onDraw(canvas);
            canvas.restore();
        } else {
            super.onDraw(canvas);
        }
        if (pleVar.R1) {
            float f3 = pleVar.s1;
            if (f3 > 0.0f) {
                canvas.drawColor(ro2.p(-16777216, (int) (f3 * 255.0f * pleVar.t1)));
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ple pleVar = this.O;
        itf itfVar = pleVar.A1;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        itfVar.getClass();
        float a = itf.a(measuredWidth, measuredHeight);
        pleVar.D1 = a;
        if (pleVar.J1) {
            setScaleX(a);
            setScaleY(pleVar.D1);
        }
        if (pleVar.b == 2) {
            getMeasuredWidth();
            getMeasuredHeight();
        }
        int measuredWidth2 = getMeasuredWidth() + (getMeasuredHeight() << 16);
        if (pleVar.g2 != measuredWidth2) {
            pleVar.f2 = false;
            Bitmap bitmap = pleVar.H1;
            if (bitmap != null) {
                int measuredHeight2 = (int) ((getMeasuredHeight() / pleVar.H1.getHeight()) * bitmap.getWidth());
                if (measuredHeight2 - getMeasuredWidth() > 100) {
                    pleVar.f2 = true;
                    pleVar.e2 = (int) ((pleVar.H1.getHeight() / getMeasuredHeight()) * getMeasuredWidth());
                    float measuredWidth3 = (measuredHeight2 - getMeasuredWidth()) / 2.0f;
                    pleVar.c2 = measuredWidth3;
                    pleVar.d2 = measuredWidth3;
                    pleVar.b2 = measuredWidth3 * 2.0f;
                    u(measuredHeight2, getMeasuredHeight());
                    this.w = true;
                    pleVar.f1();
                }
            }
            if (!pleVar.f2) {
                u(-1, -1);
                this.w = false;
            }
        }
        pleVar.g2 = measuredWidth2;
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
