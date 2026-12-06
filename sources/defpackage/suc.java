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
public final class suc extends View {
    public boolean E;
    public boolean F;
    public int G;
    public boolean H;
    public final irc I;
    public final Paint J;
    public final Rect K;
    public final boolean L;
    public final fwc[] a;
    public final fwc[] b;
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

    public suc(Activity activity, TLRPC.User user, irc ircVar) {
        super(activity);
        Paint paint = new Paint(1);
        this.J = paint;
        this.K = new Rect();
        boolean e = wc6.e(512);
        this.L = e;
        this.I = ircVar;
        if (!e) {
            return;
        }
        this.a = new fwc[]{new fwc(user, this, ul.M(32.0f)), new fwc(user, this, ul.M(28.0f)), new fwc(user, this, ul.M(35.0f)), new fwc(user, this, ul.M(28.0f)), new fwc(user, this, ul.M(26.0f))};
        this.b = new fwc[]{new fwc(user, this, ul.M(32.0f)), new fwc(user, this, ul.M(28.0f)), new fwc(user, this, ul.M(35.0f)), new fwc(user, this, ul.M(28.0f)), new fwc(user, this, ul.M(26.0f))};
        ircVar.a(this);
        setLayerType(2, null);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    @Override
    public final void onAttachedToWindow() {
        fwc[] fwcVarArr;
        fwc[] fwcVarArr2;
        super.onAttachedToWindow();
        if (this.L) {
            for (fwc fwcVar : this.a) {
                hm hmVar = fwcVar.a;
                if (hmVar != null) {
                    hmVar.a();
                    ValueAnimator valueAnimator = fwcVar.b;
                    if (valueAnimator != null) {
                        valueAnimator.start();
                    }
                }
            }
            for (fwc fwcVar2 : this.b) {
                hm hmVar2 = fwcVar2.a;
                if (hmVar2 != null) {
                    hmVar2.a();
                    ValueAnimator valueAnimator2 = fwcVar2.b;
                    if (valueAnimator2 != null) {
                        valueAnimator2.start();
                    }
                }
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        fwc[] fwcVarArr;
        fwc[] fwcVarArr2;
        super.onDetachedFromWindow();
        if (this.L) {
            for (fwc fwcVar : this.a) {
                hm hmVar = fwcVar.a;
                if (hmVar != null) {
                    ValueAnimator valueAnimator = fwcVar.b;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        fwcVar.b = null;
                    }
                    hmVar.b();
                }
            }
            for (fwc fwcVar2 : this.b) {
                hm hmVar2 = fwcVar2.a;
                if (hmVar2 != null) {
                    ValueAnimator valueAnimator2 = fwcVar2.b;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                        fwcVar2.b = null;
                    }
                    hmVar2.b();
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
        irc ircVar = this.I;
        ircVar.d(x, y);
        int measuredWidth = getMeasuredWidth() / 2;
        fwc[] fwcVarArr = this.a;
        fwcVarArr[0].b((measuredWidth - ul.M(120.0f)) - this.d, ul.M(120.0f) - this.r);
        fwcVarArr[1].b((measuredWidth - ul.M(180.0f)) - this.e, ul.M(150.0f) - this.s);
        fwcVarArr[2].b((measuredWidth - ul.M(150.0f)) - this.f, ul.M(185.0f) - this.w);
        fwcVarArr[3].b((measuredWidth - ul.M(176.0f)) - this.h, ul.M(240.0f) - this.x);
        fwcVarArr[4].b((measuredWidth - ul.M(130.0f)) - this.n, ul.M(265.0f) - this.y);
        for (fwc fwcVar : fwcVarArr) {
            fwcVar.a(canvas);
        }
        fwc[] fwcVarArr2 = this.b;
        fwcVarArr2[0].b(ul.M(50.0f) + measuredWidth + this.d, ul.M(120.0f) - this.r);
        fwcVarArr2[1].b(ul.M(110.0f) + measuredWidth + this.e, ul.M(150.0f) - this.s);
        fwcVarArr2[2].b(ul.M(80.0f) + measuredWidth + this.f, ul.M(185.0f) - this.w);
        fwcVarArr2[3].b(ul.M(106.0f) + measuredWidth + this.h, ul.M(240.0f) - this.x);
        fwcVarArr2[4].b(ul.M(60.0f) + measuredWidth + this.n, ul.M(265.0f) - this.y);
        for (fwc fwcVar2 : fwcVarArr2) {
            fwcVar2.a(canvas);
        }
        int alpha = ircVar.b().getAlpha();
        Paint paint = this.J;
        paint.setAlpha(255);
        canvas.saveLayer(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint, 31);
        ircVar.b().setAlpha(255);
        canvas.drawRect(rect, ircVar.b());
        ircVar.b().setAlpha(alpha);
        if (ircVar.e) {
            int alpha2 = ((Paint) ircVar.d.a).getAlpha();
            ((Paint) ircVar.d.a).setAlpha(255);
            canvas.drawRect(rect, (Paint) ircVar.d.a);
            ((Paint) ircVar.d.a).setAlpha(alpha2);
        }
        canvas.restore();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        fwc[] fwcVarArr;
        fwc[] fwcVarArr2;
        super.onLayout(z, i, i2, i3, i4);
        if (this.L) {
            for (fwc fwcVar : this.a) {
                int measuredWidth = getMeasuredWidth();
                getMeasuredHeight();
                fwcVar.o = measuredWidth;
                fwcVar.k.invalidate();
            }
            for (fwc fwcVar2 : this.b) {
                int measuredWidth2 = getMeasuredWidth();
                getMeasuredHeight();
                fwcVar2.o = measuredWidth2;
                fwcVar2.k.invalidate();
            }
        }
    }

    public void setState(boolean z) {
        this.H = z;
        invalidate();
    }
}
