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
public final class dxc extends View {
    public boolean E;
    public boolean F;
    public int G;
    public boolean H;
    public final stc I;
    public final Paint J;
    public final Rect K;
    public final boolean L;
    public final syc[] a;
    public final syc[] b;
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

    public dxc(Activity activity, TLRPC.User user, stc stcVar) {
        super(activity);
        Paint paint = new Paint(1);
        this.J = paint;
        this.K = new Rect();
        boolean e = ye6.e(512);
        this.L = e;
        this.I = stcVar;
        if (!e) {
            return;
        }
        this.a = new syc[]{new syc(user, this, bm.M(32.0f)), new syc(user, this, bm.M(28.0f)), new syc(user, this, bm.M(35.0f)), new syc(user, this, bm.M(28.0f)), new syc(user, this, bm.M(26.0f))};
        this.b = new syc[]{new syc(user, this, bm.M(32.0f)), new syc(user, this, bm.M(28.0f)), new syc(user, this, bm.M(35.0f)), new syc(user, this, bm.M(28.0f)), new syc(user, this, bm.M(26.0f))};
        stcVar.a(this);
        setLayerType(2, null);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    @Override
    public final void onAttachedToWindow() {
        syc[] sycVarArr;
        syc[] sycVarArr2;
        super.onAttachedToWindow();
        if (this.L) {
            for (syc sycVar : this.a) {
                om omVar = sycVar.a;
                if (omVar != null) {
                    omVar.a();
                    ValueAnimator valueAnimator = sycVar.b;
                    if (valueAnimator != null) {
                        valueAnimator.start();
                    }
                }
            }
            for (syc sycVar2 : this.b) {
                om omVar2 = sycVar2.a;
                if (omVar2 != null) {
                    omVar2.a();
                    ValueAnimator valueAnimator2 = sycVar2.b;
                    if (valueAnimator2 != null) {
                        valueAnimator2.start();
                    }
                }
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        syc[] sycVarArr;
        syc[] sycVarArr2;
        super.onDetachedFromWindow();
        if (this.L) {
            for (syc sycVar : this.a) {
                om omVar = sycVar.a;
                if (omVar != null) {
                    ValueAnimator valueAnimator = sycVar.b;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        sycVar.b = null;
                    }
                    omVar.b();
                }
            }
            for (syc sycVar2 : this.b) {
                om omVar2 = sycVar2.a;
                if (omVar2 != null) {
                    ValueAnimator valueAnimator2 = sycVar2.b;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                        sycVar2.b = null;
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
        stc stcVar = this.I;
        stcVar.d(x, y);
        int measuredWidth = getMeasuredWidth() / 2;
        syc[] sycVarArr = this.a;
        sycVarArr[0].b((measuredWidth - bm.M(120.0f)) - this.d, bm.M(120.0f) - this.r);
        sycVarArr[1].b((measuredWidth - bm.M(180.0f)) - this.e, bm.M(150.0f) - this.s);
        sycVarArr[2].b((measuredWidth - bm.M(150.0f)) - this.f, bm.M(185.0f) - this.w);
        sycVarArr[3].b((measuredWidth - bm.M(176.0f)) - this.h, bm.M(240.0f) - this.x);
        sycVarArr[4].b((measuredWidth - bm.M(130.0f)) - this.n, bm.M(265.0f) - this.y);
        for (syc sycVar : sycVarArr) {
            sycVar.a(canvas);
        }
        syc[] sycVarArr2 = this.b;
        sycVarArr2[0].b(bm.M(50.0f) + measuredWidth + this.d, bm.M(120.0f) - this.r);
        sycVarArr2[1].b(bm.M(110.0f) + measuredWidth + this.e, bm.M(150.0f) - this.s);
        sycVarArr2[2].b(bm.M(80.0f) + measuredWidth + this.f, bm.M(185.0f) - this.w);
        sycVarArr2[3].b(bm.M(106.0f) + measuredWidth + this.h, bm.M(240.0f) - this.x);
        sycVarArr2[4].b(bm.M(60.0f) + measuredWidth + this.n, bm.M(265.0f) - this.y);
        for (syc sycVar2 : sycVarArr2) {
            sycVar2.a(canvas);
        }
        int alpha = stcVar.b().getAlpha();
        Paint paint = this.J;
        paint.setAlpha(255);
        canvas.saveLayer(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint, 31);
        stcVar.b().setAlpha(255);
        canvas.drawRect(rect, stcVar.b());
        stcVar.b().setAlpha(alpha);
        if (stcVar.e) {
            int alpha2 = ((Paint) stcVar.d.a).getAlpha();
            ((Paint) stcVar.d.a).setAlpha(255);
            canvas.drawRect(rect, (Paint) stcVar.d.a);
            ((Paint) stcVar.d.a).setAlpha(alpha2);
        }
        canvas.restore();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        syc[] sycVarArr;
        syc[] sycVarArr2;
        super.onLayout(z, i, i2, i3, i4);
        if (this.L) {
            for (syc sycVar : this.a) {
                int measuredWidth = getMeasuredWidth();
                getMeasuredHeight();
                sycVar.o = measuredWidth;
                sycVar.k.invalidate();
            }
            for (syc sycVar2 : this.b) {
                int measuredWidth2 = getMeasuredWidth();
                getMeasuredHeight();
                sycVar2.o = measuredWidth2;
                sycVar2.k.invalidate();
            }
        }
    }

    public void setState(boolean z) {
        this.H = z;
        invalidate();
    }
}
