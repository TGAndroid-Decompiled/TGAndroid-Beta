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
public final class gxc extends View {
    public boolean E;
    public boolean F;
    public int G;
    public boolean H;
    public final utc I;
    public final Paint J;
    public final Rect K;
    public final boolean L;
    public final uyc[] a;
    public final uyc[] b;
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

    public gxc(Activity activity, TLRPC.User user, utc utcVar) {
        super(activity);
        Paint paint = new Paint(1);
        this.J = paint;
        this.K = new Rect();
        boolean e = ze6.e(512);
        this.L = e;
        this.I = utcVar;
        if (!e) {
            return;
        }
        this.a = new uyc[]{new uyc(user, this, bm.M(32.0f)), new uyc(user, this, bm.M(28.0f)), new uyc(user, this, bm.M(35.0f)), new uyc(user, this, bm.M(28.0f)), new uyc(user, this, bm.M(26.0f))};
        this.b = new uyc[]{new uyc(user, this, bm.M(32.0f)), new uyc(user, this, bm.M(28.0f)), new uyc(user, this, bm.M(35.0f)), new uyc(user, this, bm.M(28.0f)), new uyc(user, this, bm.M(26.0f))};
        utcVar.a(this);
        setLayerType(2, null);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    @Override
    public final void onAttachedToWindow() {
        uyc[] uycVarArr;
        uyc[] uycVarArr2;
        super.onAttachedToWindow();
        if (this.L) {
            for (uyc uycVar : this.a) {
                om omVar = uycVar.a;
                if (omVar != null) {
                    omVar.a();
                    ValueAnimator valueAnimator = uycVar.b;
                    if (valueAnimator != null) {
                        valueAnimator.start();
                    }
                }
            }
            for (uyc uycVar2 : this.b) {
                om omVar2 = uycVar2.a;
                if (omVar2 != null) {
                    omVar2.a();
                    ValueAnimator valueAnimator2 = uycVar2.b;
                    if (valueAnimator2 != null) {
                        valueAnimator2.start();
                    }
                }
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        uyc[] uycVarArr;
        uyc[] uycVarArr2;
        super.onDetachedFromWindow();
        if (this.L) {
            for (uyc uycVar : this.a) {
                om omVar = uycVar.a;
                if (omVar != null) {
                    ValueAnimator valueAnimator = uycVar.b;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        uycVar.b = null;
                    }
                    omVar.b();
                }
            }
            for (uyc uycVar2 : this.b) {
                om omVar2 = uycVar2.a;
                if (omVar2 != null) {
                    ValueAnimator valueAnimator2 = uycVar2.b;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                        uycVar2.b = null;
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
        utc utcVar = this.I;
        utcVar.d(x, y);
        int measuredWidth = getMeasuredWidth() / 2;
        uyc[] uycVarArr = this.a;
        uycVarArr[0].b((measuredWidth - bm.M(120.0f)) - this.d, bm.M(120.0f) - this.r);
        uycVarArr[1].b((measuredWidth - bm.M(180.0f)) - this.e, bm.M(150.0f) - this.s);
        uycVarArr[2].b((measuredWidth - bm.M(150.0f)) - this.f, bm.M(185.0f) - this.w);
        uycVarArr[3].b((measuredWidth - bm.M(176.0f)) - this.h, bm.M(240.0f) - this.x);
        uycVarArr[4].b((measuredWidth - bm.M(130.0f)) - this.n, bm.M(265.0f) - this.y);
        for (uyc uycVar : uycVarArr) {
            uycVar.a(canvas);
        }
        uyc[] uycVarArr2 = this.b;
        uycVarArr2[0].b(bm.M(50.0f) + measuredWidth + this.d, bm.M(120.0f) - this.r);
        uycVarArr2[1].b(bm.M(110.0f) + measuredWidth + this.e, bm.M(150.0f) - this.s);
        uycVarArr2[2].b(bm.M(80.0f) + measuredWidth + this.f, bm.M(185.0f) - this.w);
        uycVarArr2[3].b(bm.M(106.0f) + measuredWidth + this.h, bm.M(240.0f) - this.x);
        uycVarArr2[4].b(bm.M(60.0f) + measuredWidth + this.n, bm.M(265.0f) - this.y);
        for (uyc uycVar2 : uycVarArr2) {
            uycVar2.a(canvas);
        }
        int alpha = utcVar.b().getAlpha();
        Paint paint = this.J;
        paint.setAlpha(255);
        canvas.saveLayer(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint, 31);
        utcVar.b().setAlpha(255);
        canvas.drawRect(rect, utcVar.b());
        utcVar.b().setAlpha(alpha);
        if (utcVar.e) {
            int alpha2 = ((Paint) utcVar.d.a).getAlpha();
            ((Paint) utcVar.d.a).setAlpha(255);
            canvas.drawRect(rect, (Paint) utcVar.d.a);
            ((Paint) utcVar.d.a).setAlpha(alpha2);
        }
        canvas.restore();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        uyc[] uycVarArr;
        uyc[] uycVarArr2;
        super.onLayout(z, i, i2, i3, i4);
        if (this.L) {
            for (uyc uycVar : this.a) {
                int measuredWidth = getMeasuredWidth();
                getMeasuredHeight();
                uycVar.o = measuredWidth;
                uycVar.k.invalidate();
            }
            for (uyc uycVar2 : this.b) {
                int measuredWidth2 = getMeasuredWidth();
                getMeasuredHeight();
                uycVar2.o = measuredWidth2;
                uycVar2.k.invalidate();
            }
        }
    }

    public void setState(boolean z) {
        this.H = z;
        invalidate();
    }
}
