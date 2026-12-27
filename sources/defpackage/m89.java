package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public class m89 extends vg0 implements kx5 {
    public static final po k0 = new po("crossfadeProgress", (byte) 11);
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
    public qz5 d0;
    public boolean e0;
    public float f0;
    public la9 g0;
    public boolean h0;
    public float i0;
    public ca9 j0;

    public m89(Context context) {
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
    public final void a(ca9 ca9Var) {
        this.j0 = ca9Var;
    }

    public float getForegroundAlpha() {
        return this.c0;
    }

    public j22 getPrevFragment() {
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
        la9 la9Var = this.g0;
        if (la9Var != null) {
            la9Var.invalidate();
        }
        ca9 ca9Var = this.j0;
        if (ca9Var != null) {
            ca9Var.run();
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
        qz5 qz5Var = this.d0;
        if (qz5Var != null) {
            qz5Var.a();
            this.d0 = null;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        boolean z;
        da9 da9Var;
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
        la9 la9Var = this.g0;
        boolean z3 = true;
        if (la9Var != null && la9Var.getVisibility() == 0 && this.Q && this.L > 0.0f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            da9 blurDrawer = this.g0.getBlurDrawer();
            if (blurDrawer == null) {
                z3 = false;
            }
            boolean z4 = z3;
            da9Var = blurDrawer;
            z = z4;
        } else {
            da9Var = null;
        }
        if (this.h0) {
            f = (int) an.O(3.5f);
        } else {
            f = 0.0f;
        }
        float h = kl4.h(1.0f, this.c0, this.i0, (1.0f - this.f0) * f);
        pn pnVar = this.e;
        if (pnVar != null) {
            imageReceiver = pnVar.k;
        } else {
            imageReceiver = this.a;
        }
        int i2 = this.O;
        if (i2 > 0) {
            this.R.rewind();
            RectF rectF = an.P;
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
                measuredHeight = (int) (f10 - an.V1(0.0f, this.P / this.M, this.L));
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
                this.a0.h0(h, h, f9 - f17, measuredHeight - f17);
                this.a0.setAlpha(f11);
                this.a0.g(canvas);
                this.a0.h0(f13, f14, f15, f16);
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
            imageReceiver.h0(h, h, f9 - f18, measuredHeight - f18);
            float alpha2 = imageReceiver.getAlpha();
            imageReceiver.setAlpha(alpha2 * f4);
            if (this.U) {
                int i3 = imageReceiver.a1[i];
                if (z2) {
                    imageReceiver.p0(i);
                }
                imageReceiver.g(canvas);
                if (z2) {
                    imageReceiver.p0(i3);
                }
            }
            imageReceiver.setAlpha(alpha2);
        }
        if (this.c0 > f2 && this.e0 && f4 > f2) {
            ImageReceiver imageReceiver3 = this.b0;
            if (imageReceiver3.s() != null) {
                float f19 = h * f3;
                imageReceiver3.h0(h, h, f9 - f19, measuredHeight - f19);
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
            if (!this.K && !da9Var.a && this.g0.getRealPosition() != 0) {
                f5 = 1.0f;
            } else {
                f5 = 1.0f - this.L;
            }
            float f23 = h * f3;
            da9Var.d(canvas, this, f9 - f23, f22 - f23, true, f5, f4);
        }
        canvas.restore();
    }

    public void setAnimateFromImageReceiver(ImageReceiver imageReceiver) {
        this.a0 = imageReceiver;
    }

    public void setAvatarsViewPager(la9 la9Var) {
        this.g0 = la9Var;
    }

    public void setCrossfadeProgress(float f) {
        this.W = f;
        invalidate();
    }

    public void setForegroundAlpha(float f) {
        this.c0 = f;
        invalidate();
    }

    public void setForegroundImageDrawable(qz5 qz5Var) {
        if (qz5Var != null) {
            this.b0.f0(qz5Var.d);
        }
        qz5 qz5Var2 = this.d0;
        if (qz5Var2 != null) {
            qz5Var2.a();
            this.d0 = null;
        }
        this.d0 = qz5Var;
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
        this.b0.p0(i);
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

    public final void w(oz5 oz5Var, String str, Drawable drawable) {
        this.b0.b0(oz5Var, str, drawable, 0L, null, null, 0);
        qz5 qz5Var = this.d0;
        if (qz5Var != null) {
            qz5Var.a();
            this.d0 = null;
        }
    }

    @Override
    public final void invalidate(Rect rect) {
        super.invalidate(rect);
        ca9 ca9Var = this.j0;
        if (ca9Var != null) {
            ca9Var.run();
        }
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        ca9 ca9Var = this.j0;
        if (ca9Var != null) {
            ca9Var.run();
        }
    }
}
