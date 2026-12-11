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
public final class bvc extends View {
    public boolean E;
    public boolean F;
    public int G;
    public boolean H;
    public final rrc I;
    public final Paint J;
    public final Rect K;
    public final boolean L;
    public final qwc[] a;
    public final qwc[] b;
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

    public bvc(Activity activity, TLRPC.User user, rrc rrcVar) {
        super(activity);
        Paint paint = new Paint(1);
        this.J = paint;
        this.K = new Rect();
        boolean e = ae6.e(512);
        this.L = e;
        this.I = rrcVar;
        if (!e) {
            return;
        }
        this.a = new qwc[]{new qwc(user, this, am.M(32.0f)), new qwc(user, this, am.M(28.0f)), new qwc(user, this, am.M(35.0f)), new qwc(user, this, am.M(28.0f)), new qwc(user, this, am.M(26.0f))};
        this.b = new qwc[]{new qwc(user, this, am.M(32.0f)), new qwc(user, this, am.M(28.0f)), new qwc(user, this, am.M(35.0f)), new qwc(user, this, am.M(28.0f)), new qwc(user, this, am.M(26.0f))};
        rrcVar.a(this);
        setLayerType(2, null);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    @Override
    public final void onAttachedToWindow() {
        qwc[] qwcVarArr;
        qwc[] qwcVarArr2;
        super.onAttachedToWindow();
        if (this.L) {
            for (qwc qwcVar : this.a) {
                nm nmVar = qwcVar.a;
                if (nmVar != null) {
                    nmVar.a();
                    ValueAnimator valueAnimator = qwcVar.b;
                    if (valueAnimator != null) {
                        valueAnimator.start();
                    }
                }
            }
            for (qwc qwcVar2 : this.b) {
                nm nmVar2 = qwcVar2.a;
                if (nmVar2 != null) {
                    nmVar2.a();
                    ValueAnimator valueAnimator2 = qwcVar2.b;
                    if (valueAnimator2 != null) {
                        valueAnimator2.start();
                    }
                }
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        qwc[] qwcVarArr;
        qwc[] qwcVarArr2;
        super.onDetachedFromWindow();
        if (this.L) {
            for (qwc qwcVar : this.a) {
                nm nmVar = qwcVar.a;
                if (nmVar != null) {
                    ValueAnimator valueAnimator = qwcVar.b;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        qwcVar.b = null;
                    }
                    nmVar.b();
                }
            }
            for (qwc qwcVar2 : this.b) {
                nm nmVar2 = qwcVar2.a;
                if (nmVar2 != null) {
                    ValueAnimator valueAnimator2 = qwcVar2.b;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                        qwcVar2.b = null;
                    }
                    nmVar2.b();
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
        rrc rrcVar = this.I;
        rrcVar.d(x, y);
        int measuredWidth = getMeasuredWidth() / 2;
        qwc[] qwcVarArr = this.a;
        qwcVarArr[0].b((measuredWidth - am.M(120.0f)) - this.d, am.M(120.0f) - this.r);
        qwcVarArr[1].b((measuredWidth - am.M(180.0f)) - this.e, am.M(150.0f) - this.s);
        qwcVarArr[2].b((measuredWidth - am.M(150.0f)) - this.f, am.M(185.0f) - this.w);
        qwcVarArr[3].b((measuredWidth - am.M(176.0f)) - this.h, am.M(240.0f) - this.x);
        qwcVarArr[4].b((measuredWidth - am.M(130.0f)) - this.n, am.M(265.0f) - this.y);
        for (qwc qwcVar : qwcVarArr) {
            qwcVar.a(canvas);
        }
        qwc[] qwcVarArr2 = this.b;
        qwcVarArr2[0].b(am.M(50.0f) + measuredWidth + this.d, am.M(120.0f) - this.r);
        qwcVarArr2[1].b(am.M(110.0f) + measuredWidth + this.e, am.M(150.0f) - this.s);
        qwcVarArr2[2].b(am.M(80.0f) + measuredWidth + this.f, am.M(185.0f) - this.w);
        qwcVarArr2[3].b(am.M(106.0f) + measuredWidth + this.h, am.M(240.0f) - this.x);
        qwcVarArr2[4].b(am.M(60.0f) + measuredWidth + this.n, am.M(265.0f) - this.y);
        for (qwc qwcVar2 : qwcVarArr2) {
            qwcVar2.a(canvas);
        }
        int alpha = rrcVar.b().getAlpha();
        Paint paint = this.J;
        paint.setAlpha(255);
        canvas.saveLayer(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint, 31);
        rrcVar.b().setAlpha(255);
        canvas.drawRect(rect, rrcVar.b());
        rrcVar.b().setAlpha(alpha);
        if (rrcVar.e) {
            int alpha2 = ((Paint) rrcVar.d.a).getAlpha();
            ((Paint) rrcVar.d.a).setAlpha(255);
            canvas.drawRect(rect, (Paint) rrcVar.d.a);
            ((Paint) rrcVar.d.a).setAlpha(alpha2);
        }
        canvas.restore();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        qwc[] qwcVarArr;
        qwc[] qwcVarArr2;
        super.onLayout(z, i, i2, i3, i4);
        if (this.L) {
            for (qwc qwcVar : this.a) {
                int measuredWidth = getMeasuredWidth();
                getMeasuredHeight();
                qwcVar.o = measuredWidth;
                qwcVar.k.invalidate();
            }
            for (qwc qwcVar2 : this.b) {
                int measuredWidth2 = getMeasuredWidth();
                getMeasuredHeight();
                qwcVar2.o = measuredWidth2;
                qwcVar2.k.invalidate();
            }
        }
    }

    public void setState(boolean z) {
        this.H = z;
        invalidate();
    }
}
