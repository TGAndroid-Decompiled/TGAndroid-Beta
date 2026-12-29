package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.view.View;
public final class qnf extends View {
    public boolean H;
    public boolean I;
    public int J;
    public boolean K;
    public final gkf L;
    public final Paint M;
    public final Rect N;
    public final boolean O;
    public final epf[] a;
    public final epf[] b;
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

    public qnf(Activity activity, k2d k2dVar, gkf gkfVar) {
        super(activity);
        Paint paint = new Paint(1);
        this.M = paint;
        this.N = new Rect();
        boolean e = tuh.e(512);
        this.O = e;
        this.L = gkfVar;
        if (!e) {
            return;
        }
        this.a = new epf[]{new epf(k2dVar, this, nm.M(32.0f)), new epf(k2dVar, this, nm.M(28.0f)), new epf(k2dVar, this, nm.M(35.0f)), new epf(k2dVar, this, nm.M(28.0f)), new epf(k2dVar, this, nm.M(26.0f))};
        this.b = new epf[]{new epf(k2dVar, this, nm.M(32.0f)), new epf(k2dVar, this, nm.M(28.0f)), new epf(k2dVar, this, nm.M(35.0f)), new epf(k2dVar, this, nm.M(28.0f)), new epf(k2dVar, this, nm.M(26.0f))};
        gkfVar.a(this);
        setLayerType(2, null);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    @Override
    public final void onAttachedToWindow() {
        epf[] epfVarArr;
        epf[] epfVarArr2;
        super.onAttachedToWindow();
        if (this.O) {
            for (epf epfVar : this.a) {
                an anVar = epfVar.a;
                if (anVar != null) {
                    anVar.a();
                    ValueAnimator valueAnimator = epfVar.b;
                    if (valueAnimator != null) {
                        valueAnimator.start();
                    }
                }
            }
            for (epf epfVar2 : this.b) {
                an anVar2 = epfVar2.a;
                if (anVar2 != null) {
                    anVar2.a();
                    ValueAnimator valueAnimator2 = epfVar2.b;
                    if (valueAnimator2 != null) {
                        valueAnimator2.start();
                    }
                }
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        epf[] epfVarArr;
        epf[] epfVarArr2;
        super.onDetachedFromWindow();
        if (this.O) {
            for (epf epfVar : this.a) {
                an anVar = epfVar.a;
                if (anVar != null) {
                    ValueAnimator valueAnimator = epfVar.b;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        epfVar.b = null;
                    }
                    anVar.b();
                }
            }
            for (epf epfVar2 : this.b) {
                an anVar2 = epfVar2.a;
                if (anVar2 != null) {
                    ValueAnimator valueAnimator2 = epfVar2.b;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                        epfVar2.b = null;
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
        gkf gkfVar = this.L;
        gkfVar.d(x, y);
        int measuredWidth = getMeasuredWidth() / 2;
        epf[] epfVarArr = this.a;
        epfVarArr[0].b((measuredWidth - nm.M(120.0f)) - this.d, nm.M(120.0f) - this.r);
        epfVarArr[1].b((measuredWidth - nm.M(180.0f)) - this.e, nm.M(150.0f) - this.s);
        epfVarArr[2].b((measuredWidth - nm.M(150.0f)) - this.f, nm.M(185.0f) - this.w);
        epfVarArr[3].b((measuredWidth - nm.M(176.0f)) - this.h, nm.M(240.0f) - this.x);
        epfVarArr[4].b((measuredWidth - nm.M(130.0f)) - this.n, nm.M(265.0f) - this.y);
        for (epf epfVar : epfVarArr) {
            epfVar.a(canvas);
        }
        epf[] epfVarArr2 = this.b;
        epfVarArr2[0].b(nm.M(50.0f) + measuredWidth + this.d, nm.M(120.0f) - this.r);
        epfVarArr2[1].b(nm.M(110.0f) + measuredWidth + this.e, nm.M(150.0f) - this.s);
        epfVarArr2[2].b(nm.M(80.0f) + measuredWidth + this.f, nm.M(185.0f) - this.w);
        epfVarArr2[3].b(nm.M(106.0f) + measuredWidth + this.h, nm.M(240.0f) - this.x);
        epfVarArr2[4].b(nm.M(60.0f) + measuredWidth + this.n, nm.M(265.0f) - this.y);
        for (epf epfVar2 : epfVarArr2) {
            epfVar2.a(canvas);
        }
        int alpha = gkfVar.b().getAlpha();
        Paint paint = this.M;
        paint.setAlpha(255);
        canvas.saveLayer(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint, 31);
        gkfVar.b().setAlpha(255);
        canvas.drawRect(rect, gkfVar.b());
        gkfVar.b().setAlpha(alpha);
        if (gkfVar.e) {
            int alpha2 = ((Paint) gkfVar.d.a).getAlpha();
            ((Paint) gkfVar.d.a).setAlpha(255);
            canvas.drawRect(rect, (Paint) gkfVar.d.a);
            ((Paint) gkfVar.d.a).setAlpha(alpha2);
        }
        canvas.restore();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        epf[] epfVarArr;
        epf[] epfVarArr2;
        super.onLayout(z, i, i2, i3, i4);
        if (this.O) {
            for (epf epfVar : this.a) {
                int measuredWidth = getMeasuredWidth();
                getMeasuredHeight();
                epfVar.o = measuredWidth;
                epfVar.k.invalidate();
            }
            for (epf epfVar2 : this.b) {
                int measuredWidth2 = getMeasuredWidth();
                getMeasuredHeight();
                epfVar2.o = measuredWidth2;
                epfVar2.k.invalidate();
            }
        }
    }

    public void setState(boolean z) {
        this.K = z;
        invalidate();
    }
}
