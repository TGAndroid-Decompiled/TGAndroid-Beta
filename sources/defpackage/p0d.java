package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class p0d extends View {
    public boolean E;
    public boolean F;
    public int G;
    public boolean H;
    public final dxc I;
    public final Paint J;
    public final Rect K;
    public final boolean L;
    public final d2d[] a;
    public final d2d[] b;
    public ValueAnimator c;
    public int d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public p0d(Activity activity, TLRPC.User user, dxc dxcVar) {
        super(activity);
        Paint paint = new Paint(1);
        this.J = paint;
        this.K = new Rect();
        boolean e = nf6.e(512);
        this.L = e;
        this.I = dxcVar;
        if (!e) {
            return;
        }
        this.a = new d2d[]{new d2d(user, this, bm.M(32.0f)), new d2d(user, this, bm.M(28.0f)), new d2d(user, this, bm.M(35.0f)), new d2d(user, this, bm.M(28.0f)), new d2d(user, this, bm.M(26.0f))};
        this.b = new d2d[]{new d2d(user, this, bm.M(32.0f)), new d2d(user, this, bm.M(28.0f)), new d2d(user, this, bm.M(35.0f)), new d2d(user, this, bm.M(28.0f)), new d2d(user, this, bm.M(26.0f))};
        dxcVar.a(this);
        setLayerType(2, null);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    @Override
    public final void onAttachedToWindow() {
        d2d[] d2dVarArr;
        d2d[] d2dVarArr2;
        super.onAttachedToWindow();
        if (this.L) {
            for (d2d d2dVar : this.a) {
                om omVar = d2dVar.a;
                if (omVar != null) {
                    omVar.a();
                    ValueAnimator valueAnimator = d2dVar.b;
                    if (valueAnimator != null) {
                        valueAnimator.start();
                    }
                }
            }
            for (d2d d2dVar2 : this.b) {
                om omVar2 = d2dVar2.a;
                if (omVar2 != null) {
                    omVar2.a();
                    ValueAnimator valueAnimator2 = d2dVar2.b;
                    if (valueAnimator2 != null) {
                        valueAnimator2.start();
                    }
                }
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        d2d[] d2dVarArr;
        d2d[] d2dVarArr2;
        super.onDetachedFromWindow();
        if (this.L) {
            for (d2d d2dVar : this.a) {
                om omVar = d2dVar.a;
                if (omVar != null) {
                    ValueAnimator valueAnimator = d2dVar.b;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        d2dVar.b = null;
                    }
                    omVar.b();
                }
            }
            for (d2d d2dVar2 : this.b) {
                om omVar2 = d2dVar2.a;
                if (omVar2 != null) {
                    ValueAnimator valueAnimator2 = d2dVar2.b;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                        d2dVar2.b = null;
                    }
                    omVar2.b();
                }
            }
            ValueAnimator valueAnimator3 = this.c;
            if (valueAnimator3 != null) {
                valueAnimator3.cancel();
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (!this.L || this.H) {
            return;
        }
        int width = getWidth();
        int height = getHeight();
        Rect rect = this.K;
        rect.set(0, 0, width, height);
        float x = getX();
        float y = getY();
        dxc dxcVar = this.I;
        dxcVar.d(x, y);
        int measuredWidth = getMeasuredWidth() / 2;
        d2d[] d2dVarArr = this.a;
        d2dVarArr[0].b((measuredWidth - bm.M(120.0f)) - this.d, bm.M(120.0f) - this.r);
        d2dVarArr[1].b((measuredWidth - bm.M(180.0f)) - this.e, bm.M(150.0f) - this.s);
        d2dVarArr[2].b((measuredWidth - bm.M(150.0f)) - this.f, bm.M(185.0f) - this.w);
        d2dVarArr[3].b((measuredWidth - bm.M(176.0f)) - this.h, bm.M(240.0f) - this.x);
        d2dVarArr[4].b((measuredWidth - bm.M(130.0f)) - this.n, bm.M(265.0f) - this.y);
        for (d2d d2dVar : d2dVarArr) {
            d2dVar.a(canvas);
        }
        d2d[] d2dVarArr2 = this.b;
        d2dVarArr2[0].b(bm.M(50.0f) + measuredWidth + this.d, bm.M(120.0f) - this.r);
        d2dVarArr2[1].b(bm.M(110.0f) + measuredWidth + this.e, bm.M(150.0f) - this.s);
        d2dVarArr2[2].b(bm.M(80.0f) + measuredWidth + this.f, bm.M(185.0f) - this.w);
        d2dVarArr2[3].b(bm.M(106.0f) + measuredWidth + this.h, bm.M(240.0f) - this.x);
        d2dVarArr2[4].b(bm.M(60.0f) + measuredWidth + this.n, bm.M(265.0f) - this.y);
        for (d2d d2dVar2 : d2dVarArr2) {
            d2dVar2.a(canvas);
        }
        int alpha = dxcVar.b().getAlpha();
        Paint paint = this.J;
        paint.setAlpha(255);
        canvas.saveLayer(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint, 31);
        dxcVar.b().setAlpha(255);
        canvas.drawRect(rect, dxcVar.b());
        dxcVar.b().setAlpha(alpha);
        if (dxcVar.e) {
            int alpha2 = ((Paint) dxcVar.d.a).getAlpha();
            ((Paint) dxcVar.d.a).setAlpha(255);
            canvas.drawRect(rect, (Paint) dxcVar.d.a);
            ((Paint) dxcVar.d.a).setAlpha(alpha2);
        }
        canvas.restore();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        d2d[] d2dVarArr;
        d2d[] d2dVarArr2;
        super.onLayout(z, i, i2, i3, i4);
        if (this.L) {
            for (d2d d2dVar : this.a) {
                int measuredWidth = getMeasuredWidth();
                getMeasuredHeight();
                d2dVar.o = measuredWidth;
                d2dVar.k.invalidate();
            }
            for (d2d d2dVar2 : this.b) {
                int measuredWidth2 = getMeasuredWidth();
                getMeasuredHeight();
                d2dVar2.o = measuredWidth2;
                d2dVar2.k.invalidate();
            }
        }
    }

    public void setState(boolean z) {
        this.H = z;
        invalidate();
    }
}
