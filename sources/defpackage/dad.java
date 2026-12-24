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
public final class dad extends View {
    public boolean H;
    public boolean I;
    public int J;
    public boolean K;
    public final o6d L;
    public final Paint M;
    public final Rect N;
    public final boolean O;
    public final rbd[] a;
    public final rbd[] b;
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

    public dad(Activity activity, TLRPC.User user, o6d o6dVar) {
        super(activity);
        Paint paint = new Paint(1);
        this.M = paint;
        this.N = new Rect();
        boolean e = ol6.e(512);
        this.O = e;
        this.L = o6dVar;
        if (!e) {
            return;
        }
        this.a = new rbd[]{new rbd(user, this, cn.M(32.0f)), new rbd(user, this, cn.M(28.0f)), new rbd(user, this, cn.M(35.0f)), new rbd(user, this, cn.M(28.0f)), new rbd(user, this, cn.M(26.0f))};
        this.b = new rbd[]{new rbd(user, this, cn.M(32.0f)), new rbd(user, this, cn.M(28.0f)), new rbd(user, this, cn.M(35.0f)), new rbd(user, this, cn.M(28.0f)), new rbd(user, this, cn.M(26.0f))};
        o6dVar.a(this);
        setLayerType(2, null);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    @Override
    public final void onAttachedToWindow() {
        rbd[] rbdVarArr;
        rbd[] rbdVarArr2;
        super.onAttachedToWindow();
        if (this.O) {
            for (rbd rbdVar : this.a) {
                pn pnVar = rbdVar.a;
                if (pnVar != null) {
                    pnVar.a();
                    ValueAnimator valueAnimator = rbdVar.b;
                    if (valueAnimator != null) {
                        valueAnimator.start();
                    }
                }
            }
            for (rbd rbdVar2 : this.b) {
                pn pnVar2 = rbdVar2.a;
                if (pnVar2 != null) {
                    pnVar2.a();
                    ValueAnimator valueAnimator2 = rbdVar2.b;
                    if (valueAnimator2 != null) {
                        valueAnimator2.start();
                    }
                }
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        rbd[] rbdVarArr;
        rbd[] rbdVarArr2;
        super.onDetachedFromWindow();
        if (this.O) {
            for (rbd rbdVar : this.a) {
                pn pnVar = rbdVar.a;
                if (pnVar != null) {
                    ValueAnimator valueAnimator = rbdVar.b;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        rbdVar.b = null;
                    }
                    pnVar.b();
                }
            }
            for (rbd rbdVar2 : this.b) {
                pn pnVar2 = rbdVar2.a;
                if (pnVar2 != null) {
                    ValueAnimator valueAnimator2 = rbdVar2.b;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                        rbdVar2.b = null;
                    }
                    pnVar2.b();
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
        if (!this.O || this.K) {
            return;
        }
        int width = getWidth();
        int height = getHeight();
        Rect rect = this.N;
        rect.set(0, 0, width, height);
        float x = getX();
        float y = getY();
        o6d o6dVar = this.L;
        o6dVar.d(x, y);
        int measuredWidth = getMeasuredWidth() / 2;
        rbd[] rbdVarArr = this.a;
        rbdVarArr[0].b((measuredWidth - cn.M(120.0f)) - this.d, cn.M(120.0f) - this.r);
        rbdVarArr[1].b((measuredWidth - cn.M(180.0f)) - this.e, cn.M(150.0f) - this.s);
        rbdVarArr[2].b((measuredWidth - cn.M(150.0f)) - this.f, cn.M(185.0f) - this.w);
        rbdVarArr[3].b((measuredWidth - cn.M(176.0f)) - this.h, cn.M(240.0f) - this.x);
        rbdVarArr[4].b((measuredWidth - cn.M(130.0f)) - this.n, cn.M(265.0f) - this.y);
        for (rbd rbdVar : rbdVarArr) {
            rbdVar.a(canvas);
        }
        rbd[] rbdVarArr2 = this.b;
        rbdVarArr2[0].b(cn.M(50.0f) + measuredWidth + this.d, cn.M(120.0f) - this.r);
        rbdVarArr2[1].b(cn.M(110.0f) + measuredWidth + this.e, cn.M(150.0f) - this.s);
        rbdVarArr2[2].b(cn.M(80.0f) + measuredWidth + this.f, cn.M(185.0f) - this.w);
        rbdVarArr2[3].b(cn.M(106.0f) + measuredWidth + this.h, cn.M(240.0f) - this.x);
        rbdVarArr2[4].b(cn.M(60.0f) + measuredWidth + this.n, cn.M(265.0f) - this.y);
        for (rbd rbdVar2 : rbdVarArr2) {
            rbdVar2.a(canvas);
        }
        int alpha = o6dVar.b().getAlpha();
        Paint paint = this.M;
        paint.setAlpha(255);
        canvas.saveLayer(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint, 31);
        o6dVar.b().setAlpha(255);
        canvas.drawRect(rect, o6dVar.b());
        o6dVar.b().setAlpha(alpha);
        if (o6dVar.e) {
            int alpha2 = ((Paint) o6dVar.d.a).getAlpha();
            ((Paint) o6dVar.d.a).setAlpha(255);
            canvas.drawRect(rect, (Paint) o6dVar.d.a);
            ((Paint) o6dVar.d.a).setAlpha(alpha2);
        }
        canvas.restore();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        rbd[] rbdVarArr;
        rbd[] rbdVarArr2;
        super.onLayout(z, i, i2, i3, i4);
        if (this.O) {
            for (rbd rbdVar : this.a) {
                int measuredWidth = getMeasuredWidth();
                getMeasuredHeight();
                rbdVar.o = measuredWidth;
                rbdVar.k.invalidate();
            }
            for (rbd rbdVar2 : this.b) {
                int measuredWidth2 = getMeasuredWidth();
                getMeasuredHeight();
                rbdVar2.o = measuredWidth2;
                rbdVar2.k.invalidate();
            }
        }
    }

    public void setState(boolean z) {
        this.K = z;
        invalidate();
    }
}
