package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.view.View;
public final class vjf extends View {
    public boolean H;
    public boolean I;
    public int J;
    public boolean K;
    public final jgf L;
    public final Paint M;
    public final Rect N;
    public final boolean O;
    public final klf[] a;
    public final klf[] b;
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

    public vjf(Activity activity, qzc qzcVar, jgf jgfVar) {
        super(activity);
        Paint paint = new Paint(1);
        this.M = paint;
        this.N = new Rect();
        boolean e = crh.e(512);
        this.O = e;
        this.L = jgfVar;
        if (!e) {
            return;
        }
        this.a = new klf[]{new klf(qzcVar, this, nm.M(32.0f)), new klf(qzcVar, this, nm.M(28.0f)), new klf(qzcVar, this, nm.M(35.0f)), new klf(qzcVar, this, nm.M(28.0f)), new klf(qzcVar, this, nm.M(26.0f))};
        this.b = new klf[]{new klf(qzcVar, this, nm.M(32.0f)), new klf(qzcVar, this, nm.M(28.0f)), new klf(qzcVar, this, nm.M(35.0f)), new klf(qzcVar, this, nm.M(28.0f)), new klf(qzcVar, this, nm.M(26.0f))};
        jgfVar.a(this);
        setLayerType(2, null);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    @Override
    public final void onAttachedToWindow() {
        klf[] klfVarArr;
        klf[] klfVarArr2;
        super.onAttachedToWindow();
        if (this.O) {
            for (klf klfVar : this.a) {
                an anVar = klfVar.a;
                if (anVar != null) {
                    anVar.a();
                    ValueAnimator valueAnimator = klfVar.b;
                    if (valueAnimator != null) {
                        valueAnimator.start();
                    }
                }
            }
            for (klf klfVar2 : this.b) {
                an anVar2 = klfVar2.a;
                if (anVar2 != null) {
                    anVar2.a();
                    ValueAnimator valueAnimator2 = klfVar2.b;
                    if (valueAnimator2 != null) {
                        valueAnimator2.start();
                    }
                }
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        klf[] klfVarArr;
        klf[] klfVarArr2;
        super.onDetachedFromWindow();
        if (this.O) {
            for (klf klfVar : this.a) {
                an anVar = klfVar.a;
                if (anVar != null) {
                    ValueAnimator valueAnimator = klfVar.b;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        klfVar.b = null;
                    }
                    anVar.b();
                }
            }
            for (klf klfVar2 : this.b) {
                an anVar2 = klfVar2.a;
                if (anVar2 != null) {
                    ValueAnimator valueAnimator2 = klfVar2.b;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                        klfVar2.b = null;
                    }
                    anVar2.b();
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
        jgf jgfVar = this.L;
        jgfVar.d(x, y);
        int measuredWidth = getMeasuredWidth() / 2;
        klf[] klfVarArr = this.a;
        klfVarArr[0].b((measuredWidth - nm.M(120.0f)) - this.d, nm.M(120.0f) - this.r);
        klfVarArr[1].b((measuredWidth - nm.M(180.0f)) - this.e, nm.M(150.0f) - this.s);
        klfVarArr[2].b((measuredWidth - nm.M(150.0f)) - this.f, nm.M(185.0f) - this.w);
        klfVarArr[3].b((measuredWidth - nm.M(176.0f)) - this.h, nm.M(240.0f) - this.x);
        klfVarArr[4].b((measuredWidth - nm.M(130.0f)) - this.n, nm.M(265.0f) - this.y);
        for (klf klfVar : klfVarArr) {
            klfVar.a(canvas);
        }
        klf[] klfVarArr2 = this.b;
        klfVarArr2[0].b(nm.M(50.0f) + measuredWidth + this.d, nm.M(120.0f) - this.r);
        klfVarArr2[1].b(nm.M(110.0f) + measuredWidth + this.e, nm.M(150.0f) - this.s);
        klfVarArr2[2].b(nm.M(80.0f) + measuredWidth + this.f, nm.M(185.0f) - this.w);
        klfVarArr2[3].b(nm.M(106.0f) + measuredWidth + this.h, nm.M(240.0f) - this.x);
        klfVarArr2[4].b(nm.M(60.0f) + measuredWidth + this.n, nm.M(265.0f) - this.y);
        for (klf klfVar2 : klfVarArr2) {
            klfVar2.a(canvas);
        }
        int alpha = jgfVar.b().getAlpha();
        Paint paint = this.M;
        paint.setAlpha(255);
        canvas.saveLayer(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint, 31);
        jgfVar.b().setAlpha(255);
        canvas.drawRect(rect, jgfVar.b());
        jgfVar.b().setAlpha(alpha);
        if (jgfVar.e) {
            int alpha2 = ((Paint) jgfVar.d.a).getAlpha();
            ((Paint) jgfVar.d.a).setAlpha(255);
            canvas.drawRect(rect, (Paint) jgfVar.d.a);
            ((Paint) jgfVar.d.a).setAlpha(alpha2);
        }
        canvas.restore();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        klf[] klfVarArr;
        klf[] klfVarArr2;
        super.onLayout(z, i, i2, i3, i4);
        if (this.O) {
            for (klf klfVar : this.a) {
                int measuredWidth = getMeasuredWidth();
                getMeasuredHeight();
                klfVar.o = measuredWidth;
                klfVar.k.invalidate();
            }
            for (klf klfVar2 : this.b) {
                int measuredWidth2 = getMeasuredWidth();
                getMeasuredHeight();
                klfVar2.o = measuredWidth2;
                klfVar2.k.invalidate();
            }
        }
    }

    public void setState(boolean z) {
        this.K = z;
        invalidate();
    }
}
