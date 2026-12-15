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
public final class ixc extends View {
    public boolean E;
    public boolean F;
    public int G;
    public boolean H;
    public final wtc I;
    public final Paint J;
    public final Rect K;
    public final boolean L;
    public final wyc[] a;
    public final wyc[] b;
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

    public ixc(Activity activity, TLRPC.User user, wtc wtcVar) {
        super(activity);
        Paint paint = new Paint(1);
        this.J = paint;
        this.K = new Rect();
        boolean e = bf6.e(512);
        this.L = e;
        this.I = wtcVar;
        if (!e) {
            return;
        }
        this.a = new wyc[]{new wyc(user, this, bm.M(32.0f)), new wyc(user, this, bm.M(28.0f)), new wyc(user, this, bm.M(35.0f)), new wyc(user, this, bm.M(28.0f)), new wyc(user, this, bm.M(26.0f))};
        this.b = new wyc[]{new wyc(user, this, bm.M(32.0f)), new wyc(user, this, bm.M(28.0f)), new wyc(user, this, bm.M(35.0f)), new wyc(user, this, bm.M(28.0f)), new wyc(user, this, bm.M(26.0f))};
        wtcVar.a(this);
        setLayerType(2, null);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    @Override
    public final void onAttachedToWindow() {
        wyc[] wycVarArr;
        wyc[] wycVarArr2;
        super.onAttachedToWindow();
        if (this.L) {
            for (wyc wycVar : this.a) {
                om omVar = wycVar.a;
                if (omVar != null) {
                    omVar.a();
                    ValueAnimator valueAnimator = wycVar.b;
                    if (valueAnimator != null) {
                        valueAnimator.start();
                    }
                }
            }
            for (wyc wycVar2 : this.b) {
                om omVar2 = wycVar2.a;
                if (omVar2 != null) {
                    omVar2.a();
                    ValueAnimator valueAnimator2 = wycVar2.b;
                    if (valueAnimator2 != null) {
                        valueAnimator2.start();
                    }
                }
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        wyc[] wycVarArr;
        wyc[] wycVarArr2;
        super.onDetachedFromWindow();
        if (this.L) {
            for (wyc wycVar : this.a) {
                om omVar = wycVar.a;
                if (omVar != null) {
                    ValueAnimator valueAnimator = wycVar.b;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        wycVar.b = null;
                    }
                    omVar.b();
                }
            }
            for (wyc wycVar2 : this.b) {
                om omVar2 = wycVar2.a;
                if (omVar2 != null) {
                    ValueAnimator valueAnimator2 = wycVar2.b;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                        wycVar2.b = null;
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
        wtc wtcVar = this.I;
        wtcVar.d(x, y);
        int measuredWidth = getMeasuredWidth() / 2;
        wyc[] wycVarArr = this.a;
        wycVarArr[0].b((measuredWidth - bm.M(120.0f)) - this.d, bm.M(120.0f) - this.r);
        wycVarArr[1].b((measuredWidth - bm.M(180.0f)) - this.e, bm.M(150.0f) - this.s);
        wycVarArr[2].b((measuredWidth - bm.M(150.0f)) - this.f, bm.M(185.0f) - this.w);
        wycVarArr[3].b((measuredWidth - bm.M(176.0f)) - this.h, bm.M(240.0f) - this.x);
        wycVarArr[4].b((measuredWidth - bm.M(130.0f)) - this.n, bm.M(265.0f) - this.y);
        for (wyc wycVar : wycVarArr) {
            wycVar.a(canvas);
        }
        wyc[] wycVarArr2 = this.b;
        wycVarArr2[0].b(bm.M(50.0f) + measuredWidth + this.d, bm.M(120.0f) - this.r);
        wycVarArr2[1].b(bm.M(110.0f) + measuredWidth + this.e, bm.M(150.0f) - this.s);
        wycVarArr2[2].b(bm.M(80.0f) + measuredWidth + this.f, bm.M(185.0f) - this.w);
        wycVarArr2[3].b(bm.M(106.0f) + measuredWidth + this.h, bm.M(240.0f) - this.x);
        wycVarArr2[4].b(bm.M(60.0f) + measuredWidth + this.n, bm.M(265.0f) - this.y);
        for (wyc wycVar2 : wycVarArr2) {
            wycVar2.a(canvas);
        }
        int alpha = wtcVar.b().getAlpha();
        Paint paint = this.J;
        paint.setAlpha(255);
        canvas.saveLayer(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint, 31);
        wtcVar.b().setAlpha(255);
        canvas.drawRect(rect, wtcVar.b());
        wtcVar.b().setAlpha(alpha);
        if (wtcVar.e) {
            int alpha2 = ((Paint) wtcVar.d.a).getAlpha();
            ((Paint) wtcVar.d.a).setAlpha(255);
            canvas.drawRect(rect, (Paint) wtcVar.d.a);
            ((Paint) wtcVar.d.a).setAlpha(alpha2);
        }
        canvas.restore();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        wyc[] wycVarArr;
        wyc[] wycVarArr2;
        super.onLayout(z, i, i2, i3, i4);
        if (this.L) {
            for (wyc wycVar : this.a) {
                int measuredWidth = getMeasuredWidth();
                getMeasuredHeight();
                wycVar.o = measuredWidth;
                wycVar.k.invalidate();
            }
            for (wyc wycVar2 : this.b) {
                int measuredWidth2 = getMeasuredWidth();
                getMeasuredHeight();
                wycVar2.o = measuredWidth2;
                wycVar2.k.invalidate();
            }
        }
    }

    public void setState(boolean z) {
        this.H = z;
        invalidate();
    }
}
