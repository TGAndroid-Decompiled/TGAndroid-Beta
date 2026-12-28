package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public class tz8 extends cg0 implements vr5 {
    public static final bo k0 = new bo("crossfadeProgress", (byte) 11);
    public boolean K;
    public float L;
    public float M;
    public int N;
    public int O;
    public int P;
    public boolean Q;
    public final Path R;
    public final RectF S;
    public final Paint T;
    public boolean U;
    public float V;
    public float W;
    public ImageReceiver a0;
    public final ImageReceiver b0;
    public float c0;
    public au5 d0;
    public boolean e0;
    public float f0;
    public s19 g0;
    public boolean h0;
    public float i0;
    public i19 j0;

    public tz8(Context context) {
        super(context);
        this.N = 0;
        this.O = 0;
        this.P = 0;
        this.R = new Path();
        this.S = new RectF();
        this.U = true;
        this.V = 1.0f;
        this.e0 = true;
        this.i0 = 1.0f;
        this.j0 = null;
        setLayerType(2, null);
        this.b0 = new ImageReceiver(this);
        Paint paint = new Paint(1);
        this.T = paint;
        paint.setColor(-16777216);
    }

    @Override
    public final void a(i19 i19Var) {
        this.j0 = i19Var;
    }

    public float getForegroundAlpha() {
        return this.c0;
    }

    public o02 getPrevFragment() {
        return null;
    }

    public int getRoundRadiusForExpand() {
        if (!this.Q) {
            return getRoundRadius()[0];
        }
        return this.O;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        s19 s19Var = this.g0;
        if (s19Var != null) {
            s19Var.invalidate();
        }
        i19 i19Var = this.j0;
        if (i19Var != null) {
            i19Var.run();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.b0.H();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b0.J();
        au5 au5Var = this.d0;
        if (au5Var != null) {
            au5Var.a();
            this.d0 = null;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        boolean z;
        j19 j19Var;
        float f;
        ImageReceiver imageReceiver;
        boolean z2;
        float f2;
        float f3;
        int i;
        float f4;
        float f5;
        float f6;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        s19 s19Var = this.g0;
        boolean z3 = true;
        if (s19Var != null && s19Var.getVisibility() == 0 && this.Q && this.L > 0.0f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            j19 blurDrawer = this.g0.getBlurDrawer();
            if (blurDrawer == null) {
                z3 = false;
            }
            boolean z4 = z3;
            j19Var = blurDrawer;
            z = z4;
        } else {
            j19Var = null;
        }
        if (this.h0) {
            f = (int) nm.O(3.5f);
        } else {
            f = 0.0f;
        }
        float h = rh4.h(1.0f, this.c0, this.i0, (1.0f - this.f0) * f);
        cn cnVar = this.e;
        if (cnVar != null) {
            imageReceiver = cnVar.k;
        } else {
            imageReceiver = this.a;
        }
        int i2 = this.O;
        if (i2 > 0) {
            this.R.rewind();
            RectF rectF = nm.P;
            rectF.set(h, h, measuredWidth - h, measuredHeight - h);
            float f7 = i2;
            this.R.addRoundRect(rectF, f7, f7, Path.Direction.CW);
            canvas.clipPath(this.R);
        }
        canvas.save();
        float f8 = this.V;
        float f9 = measuredWidth;
        float f10 = measuredHeight;
        canvas.scale(f8, f8, f9 / 2.0f, f10 / 2.0f);
        if (z) {
            if (this.K) {
                measuredHeight = Math.min(measuredHeight, measuredWidth);
            } else {
                measuredHeight = (int) (f10 - nm.V1(0.0f, this.P / this.M, this.L));
            }
        }
        ImageReceiver imageReceiver2 = this.a0;
        if (imageReceiver2 != null) {
            float f11 = this.W;
            float f12 = (1.0f - f11) * 1.0f;
            if (f11 > 0.0f) {
                float f13 = imageReceiver2.O0;
                float f14 = imageReceiver2.P0;
                f3 = 2.0f;
                float f15 = imageReceiver2.Q0;
                f2 = 0.0f;
                float f16 = imageReceiver2.R0;
                float alpha = imageReceiver2.getAlpha();
                i = 0;
                float f17 = h * 2.0f;
                z2 = z;
                f6 = f12;
                this.a0.g0(h, h, f9 - f17, measuredHeight - f17);
                this.a0.setAlpha(f11);
                this.a0.g(canvas);
                this.a0.g0(f13, f14, f15, f16);
                this.a0.setAlpha(alpha);
            } else {
                z2 = z;
                f2 = 0.0f;
                f6 = f12;
                f3 = 2.0f;
                i = 0;
            }
            f4 = f6;
        } else {
            z2 = z;
            f2 = 0.0f;
            f3 = 2.0f;
            i = 0;
            f4 = 1.0f;
        }
        if (imageReceiver != null && f4 > f2 && (this.c0 < 1.0f || !this.e0)) {
            float f18 = h * f3;
            imageReceiver.g0(h, h, f9 - f18, measuredHeight - f18);
            float alpha2 = imageReceiver.getAlpha();
            imageReceiver.setAlpha(alpha2 * f4);
            if (this.U) {
                int i3 = imageReceiver.a1[i];
                if (z2) {
                    imageReceiver.o0(i);
                }
                imageReceiver.g(canvas);
                if (z2) {
                    imageReceiver.o0(i3);
                }
            }
            imageReceiver.setAlpha(alpha2);
        }
        if (this.c0 > f2 && this.e0 && f4 > f2) {
            ImageReceiver imageReceiver3 = this.b0;
            if (imageReceiver3.s() != null) {
                float f19 = h * f3;
                imageReceiver3.g0(h, h, f9 - f19, measuredHeight - f19);
                imageReceiver3.setAlpha(this.c0 * f4);
                imageReceiver3.g(canvas);
            } else {
                RectF rectF2 = this.S;
                float f20 = f2;
                rectF2.set(f20, f20, f9, measuredHeight);
                Paint paint = this.T;
                paint.setAlpha((int) (this.c0 * f4 * 255.0f));
                float f21 = imageReceiver3.a1[0];
                canvas.drawRoundRect(rectF2, f21, f21, paint);
            }
        }
        if (z2) {
            float f22 = measuredHeight;
            canvas.translate(h, h + f22);
            if (!this.K && !j19Var.a && this.g0.getRealPosition() != 0) {
                f5 = 1.0f;
            } else {
                f5 = 1.0f - this.L;
            }
            float f23 = h * f3;
            j19Var.d(canvas, this, f9 - f23, f22 - f23, true, f5, f4);
        }
        canvas.restore();
    }

    public void setAnimateFromImageReceiver(ImageReceiver imageReceiver) {
        this.a0 = imageReceiver;
    }

    public void setAvatarsViewPager(s19 s19Var) {
        this.g0 = s19Var;
    }

    public void setCrossfadeProgress(float f) {
        this.W = f;
        invalidate();
    }

    public void setForegroundAlpha(float f) {
        this.c0 = f;
        invalidate();
    }

    public void setForegroundImageDrawable(au5 au5Var) {
        if (au5Var != null) {
            this.b0.e0(au5Var.d);
        }
        au5 au5Var2 = this.d0;
        if (au5Var2 != null) {
            au5Var2.a();
            this.d0 = null;
        }
        this.d0 = au5Var;
    }

    public void setHasStories(boolean z) {
        if (this.h0 == z) {
            return;
        }
        this.h0 = z;
        invalidate();
    }

    public void setProgressToExpand(float f) {
        if (this.f0 == f) {
            return;
        }
        this.f0 = f;
        invalidate();
    }

    public void setProgressToStoriesInsets(float f) {
        if (f == this.i0) {
            return;
        }
        this.i0 = f;
        invalidate();
    }

    @Override
    public void setRoundRadius(int i) {
        super.setRoundRadius(i);
        this.b0.o0(i);
    }

    public void setRoundRadiusCollapse(int i) {
        int i2 = this.N;
        this.N = i;
        if (i2 != i) {
            super.invalidate();
        }
    }

    public void setRoundRadiusForExpand(int i) {
        if (!this.Q) {
            setRoundRadius(i);
            return;
        }
        this.O = i;
        setRoundRadius(i);
    }

    public final void v(int i) {
        this.P = i;
        this.Q = true;
    }

    public final void w(yt5 yt5Var, String str, Drawable drawable) {
        this.b0.a0(yt5Var, str, drawable, 0L, null, null, 0);
        au5 au5Var = this.d0;
        if (au5Var != null) {
            au5Var.a();
            this.d0 = null;
        }
    }

    @Override
    public final void invalidate(Rect rect) {
        super.invalidate(rect);
        i19 i19Var = this.j0;
        if (i19Var != null) {
            i19Var.run();
        }
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        i19 i19Var = this.j0;
        if (i19Var != null) {
            i19Var.run();
        }
    }
}
