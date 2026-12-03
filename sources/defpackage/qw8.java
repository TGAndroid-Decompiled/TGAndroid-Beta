package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public class qw8 extends af0 implements lsa {
    public static final cn h0 = new cn("crossfadeProgress", (byte) 11);
    public boolean H;
    public float I;
    public float J;
    public int K;
    public int L;
    public int M;
    public boolean N;
    public final Path O;
    public final RectF P;
    public final Paint Q;
    public boolean R;
    public float S;
    public float T;
    public ImageReceiver U;
    public final ImageReceiver V;
    public float W;
    public fr5 a0;
    public boolean b0;
    public float c0;
    public ny8 d0;
    public boolean e0;
    public float f0;
    public Runnable g0;

    public qw8(Context context) {
        super(context);
        this.K = 0;
        this.L = 0;
        this.M = 0;
        this.O = new Path();
        this.P = new RectF();
        this.R = true;
        this.S = 1.0f;
        this.b0 = true;
        this.f0 = 1.0f;
        this.g0 = null;
        setLayerType(2, null);
        this.V = new ImageReceiver(this);
        Paint paint = new Paint(1);
        this.Q = paint;
        paint.setColor(-16777216);
    }

    @Override
    public final void d(Runnable runnable) {
        this.g0 = runnable;
    }

    public float getForegroundAlpha() {
        return this.W;
    }

    public l02 getPrevFragment() {
        return null;
    }

    public int getRoundRadiusForExpand() {
        if (!this.N) {
            return getRoundRadius()[0];
        }
        return this.L;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        ny8 ny8Var = this.d0;
        if (ny8Var != null) {
            ny8Var.invalidate();
        }
        Runnable runnable = this.g0;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.V.I();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.V.K();
        fr5 fr5Var = this.a0;
        if (fr5Var != null) {
            fr5Var.a();
            this.a0 = null;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        boolean z;
        fy8 fy8Var;
        float f;
        ImageReceiver imageReceiver;
        boolean z2;
        float f2;
        int i;
        float f3;
        float f4;
        float f5;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        ny8 ny8Var = this.d0;
        boolean z3 = true;
        if (ny8Var != null && ny8Var.getVisibility() == 0 && this.N && this.I > 0.0f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            fy8 blurDrawer = this.d0.getBlurDrawer();
            if (blurDrawer == null) {
                z3 = false;
            }
            boolean z4 = z3;
            fy8Var = blurDrawer;
            z = z4;
        } else {
            fy8Var = null;
        }
        if (this.e0) {
            f = (int) ol.O(3.5f);
        } else {
            f = 0.0f;
        }
        float z5 = ig4.z(1.0f, this.W, this.f0, (1.0f - this.c0) * f);
        dm dmVar = this.e;
        if (dmVar != null) {
            imageReceiver = dmVar.k;
        } else {
            imageReceiver = this.a;
        }
        int i2 = this.L;
        if (i2 > 0) {
            this.O.rewind();
            RectF rectF = ol.P;
            rectF.set(z5, z5, measuredWidth - z5, measuredHeight - z5);
            float f6 = i2;
            this.O.addRoundRect(rectF, f6, f6, Path.Direction.CW);
            canvas.clipPath(this.O);
        }
        canvas.save();
        float f7 = this.S;
        float f8 = measuredWidth;
        float f9 = measuredHeight;
        canvas.scale(f7, f7, f8 / 2.0f, f9 / 2.0f);
        if (z) {
            if (this.H) {
                measuredHeight = Math.min(measuredHeight, measuredWidth);
            } else {
                measuredHeight = (int) (f9 - ol.S1(0.0f, this.M / this.J, this.I));
            }
        }
        ImageReceiver imageReceiver2 = this.U;
        if (imageReceiver2 != null) {
            float f10 = this.T;
            float f11 = (1.0f - f10) * 1.0f;
            if (f10 > 0.0f) {
                float f12 = imageReceiver2.L0;
                float f13 = imageReceiver2.M0;
                f2 = 0.0f;
                float f14 = imageReceiver2.N0;
                i = 0;
                float f15 = imageReceiver2.O0;
                float alpha = imageReceiver2.getAlpha();
                float f16 = z5 * 2.0f;
                z2 = z;
                f5 = f11;
                this.U.i0(z5, z5, f8 - f16, measuredHeight - f16);
                this.U.setAlpha(f10);
                this.U.h(canvas, null);
                this.U.i0(f12, f13, f14, f15);
                this.U.setAlpha(alpha);
            } else {
                z2 = z;
                f2 = 0.0f;
                f5 = f11;
                i = 0;
            }
            f3 = f5;
        } else {
            z2 = z;
            f2 = 0.0f;
            i = 0;
            f3 = 1.0f;
        }
        if (imageReceiver != null && f3 > f2 && (this.W < 1.0f || !this.b0)) {
            float f17 = z5 * 2.0f;
            imageReceiver.i0(z5, z5, f8 - f17, measuredHeight - f17);
            float alpha2 = imageReceiver.getAlpha();
            imageReceiver.setAlpha(alpha2 * f3);
            if (this.R) {
                int i3 = imageReceiver.X0[i];
                if (z2) {
                    imageReceiver.q0(i);
                }
                imageReceiver.h(canvas, null);
                if (z2) {
                    imageReceiver.q0(i3);
                }
            }
            imageReceiver.setAlpha(alpha2);
        }
        if (this.W > f2 && this.b0 && f3 > f2) {
            ImageReceiver imageReceiver3 = this.V;
            if (imageReceiver3.t() != null) {
                float f18 = z5 * 2.0f;
                imageReceiver3.i0(z5, z5, f8 - f18, measuredHeight - f18);
                imageReceiver3.setAlpha(this.W * f3);
                imageReceiver3.h(canvas, null);
            } else {
                RectF rectF2 = this.P;
                float f19 = f2;
                rectF2.set(f19, f19, f8, measuredHeight);
                Paint paint = this.Q;
                paint.setAlpha((int) (this.W * f3 * 255.0f));
                float f20 = imageReceiver3.X0[0];
                canvas.drawRoundRect(rectF2, f20, f20, paint);
            }
        }
        if (z2) {
            float f21 = measuredHeight;
            canvas.translate(z5, z5 + f21);
            if (!this.H && !fy8Var.a && this.d0.getRealPosition() != 0) {
                f4 = 1.0f;
            } else {
                f4 = 1.0f - this.I;
            }
            float f22 = z5 * 2.0f;
            fy8Var.d(canvas, this, f8 - f22, f21 - f22, true, f4, f3);
        }
        canvas.restore();
    }

    public void setAnimateFromImageReceiver(ImageReceiver imageReceiver) {
        this.U = imageReceiver;
    }

    public void setAvatarsViewPager(ny8 ny8Var) {
        this.d0 = ny8Var;
    }

    public void setCrossfadeProgress(float f) {
        this.T = f;
        invalidate();
    }

    public void setForegroundAlpha(float f) {
        this.W = f;
        invalidate();
    }

    public void setForegroundImageDrawable(fr5 fr5Var) {
        if (fr5Var != null) {
            this.V.g0(fr5Var.d);
        }
        fr5 fr5Var2 = this.a0;
        if (fr5Var2 != null) {
            fr5Var2.a();
            this.a0 = null;
        }
        this.a0 = fr5Var;
    }

    public void setHasStories(boolean z) {
        if (this.e0 == z) {
            return;
        }
        this.e0 = z;
        invalidate();
    }

    public void setProgressToExpand(float f) {
        if (this.c0 == f) {
            return;
        }
        this.c0 = f;
        invalidate();
    }

    public void setProgressToStoriesInsets(float f) {
        if (f == this.f0) {
            return;
        }
        this.f0 = f;
        invalidate();
    }

    @Override
    public void setRoundRadius(int i) {
        super.setRoundRadius(i);
        this.V.q0(i);
    }

    public void setRoundRadiusCollapse(int i) {
        int i2 = this.K;
        this.K = i;
        if (i2 != i) {
            super.invalidate();
        }
    }

    public void setRoundRadiusForExpand(int i) {
        if (!this.N) {
            setRoundRadius(i);
            return;
        }
        this.L = i;
        setRoundRadius(i);
    }

    public final void v(int i) {
        this.M = i;
        this.N = true;
    }

    public final void w(cr5 cr5Var, String str, Drawable drawable) {
        this.V.c0(cr5Var, str, drawable, 0L, null, null, 0);
        fr5 fr5Var = this.a0;
        if (fr5Var != null) {
            fr5Var.a();
            this.a0 = null;
        }
    }

    @Override
    public final void invalidate(Rect rect) {
        super.invalidate(rect);
        Runnable runnable = this.g0;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        Runnable runnable = this.g0;
        if (runnable != null) {
            runnable.run();
        }
    }
}
