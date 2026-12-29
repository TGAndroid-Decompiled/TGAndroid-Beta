package defpackage;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
public final class foe extends cg0 {
    public Drawable K;
    public final boolean L;
    public float M;
    public float N;
    public final ooe O;

    public foe(ooe ooeVar, Activity activity) {
        super(activity);
        this.O = ooeVar;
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
        ooe ooeVar = this.O;
        if (z) {
            Drawable drawable = this.K;
            if (!(drawable instanceof ColorDrawable) && !(drawable instanceof GradientDrawable) && !(drawable instanceof bp7)) {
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
                        int ceil = (int) Math.ceil(this.K.getIntrinsicWidth() * max * ooeVar.D1);
                        int ceil2 = (int) Math.ceil(this.K.getIntrinsicHeight() * max * ooeVar.D1);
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
        if (ooeVar.f2) {
            if (!ooeVar.c.isFinished() && ooeVar.c.computeScrollOffset()) {
                if (ooeVar.c.getStartX() < ooeVar.b2 && ooeVar.c.getStartX() > 0) {
                    ooeVar.c2 = ooeVar.c.getCurrX();
                }
                ooeVar.f1();
                invalidate();
            }
            canvas.save();
            float f2 = -ooeVar.c2;
            this.M = f2;
            canvas.translate(f2, 0.0f);
            super.onDraw(canvas);
            canvas.restore();
        } else {
            super.onDraw(canvas);
        }
        if (ooeVar.R1) {
            float f3 = ooeVar.s1;
            if (f3 > 0.0f) {
                canvas.drawColor(so2.p(-16777216, (int) (f3 * 255.0f * ooeVar.t1)));
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ooe ooeVar = this.O;
        dxf dxfVar = ooeVar.A1;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        dxfVar.getClass();
        float a = dxf.a(measuredWidth, measuredHeight);
        ooeVar.D1 = a;
        if (ooeVar.J1) {
            setScaleX(a);
            setScaleY(ooeVar.D1);
        }
        if (ooeVar.b == 2) {
            getMeasuredWidth();
            getMeasuredHeight();
        }
        int measuredWidth2 = getMeasuredWidth() + (getMeasuredHeight() << 16);
        if (ooeVar.g2 != measuredWidth2) {
            ooeVar.f2 = false;
            Bitmap bitmap = ooeVar.H1;
            if (bitmap != null) {
                int measuredHeight2 = (int) ((getMeasuredHeight() / ooeVar.H1.getHeight()) * bitmap.getWidth());
                if (measuredHeight2 - getMeasuredWidth() > 100) {
                    ooeVar.f2 = true;
                    ooeVar.e2 = (int) ((ooeVar.H1.getHeight() / getMeasuredHeight()) * getMeasuredWidth());
                    float measuredWidth3 = (measuredHeight2 - getMeasuredWidth()) / 2.0f;
                    ooeVar.c2 = measuredWidth3;
                    ooeVar.d2 = measuredWidth3;
                    ooeVar.b2 = measuredWidth3 * 2.0f;
                    u(measuredHeight2, getMeasuredHeight());
                    this.w = true;
                    ooeVar.f1();
                }
            }
            if (!ooeVar.f2) {
                u(-1, -1);
                this.w = false;
            }
        }
        ooeVar.g2 = measuredWidth2;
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
