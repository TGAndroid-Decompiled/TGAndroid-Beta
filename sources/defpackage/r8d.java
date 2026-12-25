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
public final class r8d extends View {
    public boolean H;
    public boolean I;
    public int J;
    public boolean K;
    public final d5d L;
    public final Paint M;
    public final Rect N;
    public final boolean O;
    public final had[] a;
    public final had[] b;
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

    public r8d(Activity activity, TLRPC.User user, d5d d5dVar) {
        super(activity);
        Paint paint = new Paint(1);
        this.M = paint;
        this.N = new Rect();
        boolean e = ml6.e(512);
        this.O = e;
        this.L = d5dVar;
        if (!e) {
            return;
        }
        this.a = new had[]{new had(user, this, cn.M(32.0f)), new had(user, this, cn.M(28.0f)), new had(user, this, cn.M(35.0f)), new had(user, this, cn.M(28.0f)), new had(user, this, cn.M(26.0f))};
        this.b = new had[]{new had(user, this, cn.M(32.0f)), new had(user, this, cn.M(28.0f)), new had(user, this, cn.M(35.0f)), new had(user, this, cn.M(28.0f)), new had(user, this, cn.M(26.0f))};
        d5dVar.a(this);
        setLayerType(2, null);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    @Override
    public final void onAttachedToWindow() {
        had[] hadVarArr;
        had[] hadVarArr2;
        super.onAttachedToWindow();
        if (this.O) {
            for (had hadVar : this.a) {
                pn pnVar = hadVar.a;
                if (pnVar != null) {
                    pnVar.a();
                    ValueAnimator valueAnimator = hadVar.b;
                    if (valueAnimator != null) {
                        valueAnimator.start();
                    }
                }
            }
            for (had hadVar2 : this.b) {
                pn pnVar2 = hadVar2.a;
                if (pnVar2 != null) {
                    pnVar2.a();
                    ValueAnimator valueAnimator2 = hadVar2.b;
                    if (valueAnimator2 != null) {
                        valueAnimator2.start();
                    }
                }
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        had[] hadVarArr;
        had[] hadVarArr2;
        super.onDetachedFromWindow();
        if (this.O) {
            for (had hadVar : this.a) {
                pn pnVar = hadVar.a;
                if (pnVar != null) {
                    ValueAnimator valueAnimator = hadVar.b;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        hadVar.b = null;
                    }
                    pnVar.b();
                }
            }
            for (had hadVar2 : this.b) {
                pn pnVar2 = hadVar2.a;
                if (pnVar2 != null) {
                    ValueAnimator valueAnimator2 = hadVar2.b;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                        hadVar2.b = null;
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
        d5d d5dVar = this.L;
        d5dVar.d(x, y);
        int measuredWidth = getMeasuredWidth() / 2;
        had[] hadVarArr = this.a;
        hadVarArr[0].b((measuredWidth - cn.M(120.0f)) - this.d, cn.M(120.0f) - this.r);
        hadVarArr[1].b((measuredWidth - cn.M(180.0f)) - this.e, cn.M(150.0f) - this.s);
        hadVarArr[2].b((measuredWidth - cn.M(150.0f)) - this.f, cn.M(185.0f) - this.w);
        hadVarArr[3].b((measuredWidth - cn.M(176.0f)) - this.h, cn.M(240.0f) - this.x);
        hadVarArr[4].b((measuredWidth - cn.M(130.0f)) - this.n, cn.M(265.0f) - this.y);
        for (had hadVar : hadVarArr) {
            hadVar.a(canvas);
        }
        had[] hadVarArr2 = this.b;
        hadVarArr2[0].b(cn.M(50.0f) + measuredWidth + this.d, cn.M(120.0f) - this.r);
        hadVarArr2[1].b(cn.M(110.0f) + measuredWidth + this.e, cn.M(150.0f) - this.s);
        hadVarArr2[2].b(cn.M(80.0f) + measuredWidth + this.f, cn.M(185.0f) - this.w);
        hadVarArr2[3].b(cn.M(106.0f) + measuredWidth + this.h, cn.M(240.0f) - this.x);
        hadVarArr2[4].b(cn.M(60.0f) + measuredWidth + this.n, cn.M(265.0f) - this.y);
        for (had hadVar2 : hadVarArr2) {
            hadVar2.a(canvas);
        }
        int alpha = d5dVar.b().getAlpha();
        Paint paint = this.M;
        paint.setAlpha(255);
        canvas.saveLayer(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint, 31);
        d5dVar.b().setAlpha(255);
        canvas.drawRect(rect, d5dVar.b());
        d5dVar.b().setAlpha(alpha);
        if (d5dVar.e) {
            int alpha2 = ((Paint) d5dVar.d.a).getAlpha();
            ((Paint) d5dVar.d.a).setAlpha(255);
            canvas.drawRect(rect, (Paint) d5dVar.d.a);
            ((Paint) d5dVar.d.a).setAlpha(alpha2);
        }
        canvas.restore();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        had[] hadVarArr;
        had[] hadVarArr2;
        super.onLayout(z, i, i2, i3, i4);
        if (this.O) {
            for (had hadVar : this.a) {
                int measuredWidth = getMeasuredWidth();
                getMeasuredHeight();
                hadVar.o = measuredWidth;
                hadVar.k.invalidate();
            }
            for (had hadVar2 : this.b) {
                int measuredWidth2 = getMeasuredWidth();
                getMeasuredHeight();
                hadVar2.o = measuredWidth2;
                hadVar2.k.invalidate();
            }
        }
    }

    public void setState(boolean z) {
        this.K = z;
        invalidate();
    }
}
