package defpackage;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
public final class cwb extends af0 {
    public Drawable H;
    public final boolean I;
    public float J;
    public float K;
    public final mwb L;

    public cwb(mwb mwbVar, Activity activity) {
        super(activity);
        this.L = mwbVar;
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
        mwb mwbVar = this.L;
        if (z) {
            Drawable drawable = this.H;
            if (!(drawable instanceof ColorDrawable) && !(drawable instanceof GradientDrawable) && !(drawable instanceof ml7)) {
                if (drawable instanceof BitmapDrawable) {
                    if (((BitmapDrawable) drawable).getTileModeX() == Shader.TileMode.REPEAT) {
                        canvas.save();
                        float f = 2.0f / ol.p;
                        canvas.scale(f, f);
                        this.H.setBounds(0, 0, (int) Math.ceil(getMeasuredWidth() / f), (int) Math.ceil(getMeasuredHeight() / f));
                        this.H.draw(canvas);
                        canvas.restore();
                    } else {
                        int measuredHeight = getMeasuredHeight();
                        float max = Math.max(getMeasuredWidth() / this.H.getIntrinsicWidth(), measuredHeight / this.H.getIntrinsicHeight());
                        int ceil = (int) Math.ceil(this.H.getIntrinsicWidth() * max * mwbVar.A1);
                        int ceil2 = (int) Math.ceil(this.H.getIntrinsicHeight() * max * mwbVar.A1);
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
        if (mwbVar.c2) {
            if (!mwbVar.c.isFinished() && mwbVar.c.computeScrollOffset()) {
                if (mwbVar.c.getStartX() < mwbVar.Y1 && mwbVar.c.getStartX() > 0) {
                    mwbVar.Z1 = mwbVar.c.getCurrX();
                }
                mwbVar.X0();
                invalidate();
            }
            canvas.save();
            float f2 = -mwbVar.Z1;
            this.J = f2;
            canvas.translate(f2, 0.0f);
            super.onDraw(canvas);
            canvas.restore();
        } else {
            super.onDraw(canvas);
        }
        if (mwbVar.O1) {
            float f3 = mwbVar.p1;
            if (f3 > 0.0f) {
                canvas.drawColor(lo2.o(-16777216, (int) (f3 * 255.0f * mwbVar.q1)));
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        mwb mwbVar = this.L;
        d2d d2dVar = mwbVar.x1;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        d2dVar.getClass();
        float a = d2d.a(measuredWidth, measuredHeight);
        mwbVar.A1 = a;
        if (mwbVar.G1) {
            setScaleX(a);
            setScaleY(mwbVar.A1);
        }
        if (mwbVar.b == 2) {
            getMeasuredWidth();
            getMeasuredHeight();
        }
        int measuredWidth2 = getMeasuredWidth() + (getMeasuredHeight() << 16);
        if (mwbVar.d2 != measuredWidth2) {
            mwbVar.c2 = false;
            Bitmap bitmap = mwbVar.E1;
            if (bitmap != null) {
                int measuredHeight2 = (int) ((getMeasuredHeight() / mwbVar.E1.getHeight()) * bitmap.getWidth());
                if (measuredHeight2 - getMeasuredWidth() > 100) {
                    mwbVar.c2 = true;
                    mwbVar.b2 = (int) ((mwbVar.E1.getHeight() / getMeasuredHeight()) * getMeasuredWidth());
                    float measuredWidth3 = (measuredHeight2 - getMeasuredWidth()) / 2.0f;
                    mwbVar.Z1 = measuredWidth3;
                    mwbVar.a2 = measuredWidth3;
                    mwbVar.Y1 = measuredWidth3 * 2.0f;
                    u(measuredHeight2, getMeasuredHeight());
                    this.w = true;
                    mwbVar.X0();
                }
            }
            if (!mwbVar.c2) {
                u(-1, -1);
                this.w = false;
            }
        }
        mwbVar.d2 = measuredWidth2;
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
