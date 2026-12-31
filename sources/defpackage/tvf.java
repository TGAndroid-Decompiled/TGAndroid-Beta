package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.view.View;
public final class tvf extends View {
    public boolean H;
    public boolean I;
    public int J;
    public boolean K;
    public final ksf L;
    public final Paint M;
    public final Rect N;
    public final boolean O;
    public final hxf[] a;
    public final hxf[] b;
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

    public tvf(Activity activity, s8d s8dVar, ksf ksfVar) {
        super(activity);
        Paint paint = new Paint(1);
        this.M = paint;
        this.N = new Rect();
        boolean e = a3i.e(512);
        this.O = e;
        this.L = ksfVar;
        if (!e) {
            return;
        }
        this.a = new hxf[]{new hxf(s8dVar, this, pm.M(32.0f)), new hxf(s8dVar, this, pm.M(28.0f)), new hxf(s8dVar, this, pm.M(35.0f)), new hxf(s8dVar, this, pm.M(28.0f)), new hxf(s8dVar, this, pm.M(26.0f))};
        this.b = new hxf[]{new hxf(s8dVar, this, pm.M(32.0f)), new hxf(s8dVar, this, pm.M(28.0f)), new hxf(s8dVar, this, pm.M(35.0f)), new hxf(s8dVar, this, pm.M(28.0f)), new hxf(s8dVar, this, pm.M(26.0f))};
        ksfVar.a(this);
        setLayerType(2, null);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    @Override
    public final void onAttachedToWindow() {
        hxf[] hxfVarArr;
        hxf[] hxfVarArr2;
        super.onAttachedToWindow();
        if (this.O) {
            for (hxf hxfVar : this.a) {
                cn cnVar = hxfVar.a;
                if (cnVar != null) {
                    cnVar.a();
                    ValueAnimator valueAnimator = hxfVar.b;
                    if (valueAnimator != null) {
                        valueAnimator.start();
                    }
                }
            }
            for (hxf hxfVar2 : this.b) {
                cn cnVar2 = hxfVar2.a;
                if (cnVar2 != null) {
                    cnVar2.a();
                    ValueAnimator valueAnimator2 = hxfVar2.b;
                    if (valueAnimator2 != null) {
                        valueAnimator2.start();
                    }
                }
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        hxf[] hxfVarArr;
        hxf[] hxfVarArr2;
        super.onDetachedFromWindow();
        if (this.O) {
            for (hxf hxfVar : this.a) {
                cn cnVar = hxfVar.a;
                if (cnVar != null) {
                    ValueAnimator valueAnimator = hxfVar.b;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        hxfVar.b = null;
                    }
                    cnVar.b();
                }
            }
            for (hxf hxfVar2 : this.b) {
                cn cnVar2 = hxfVar2.a;
                if (cnVar2 != null) {
                    ValueAnimator valueAnimator2 = hxfVar2.b;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                        hxfVar2.b = null;
                    }
                    cnVar2.b();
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
        ksf ksfVar = this.L;
        ksfVar.d(x, y);
        int measuredWidth = getMeasuredWidth() / 2;
        hxf[] hxfVarArr = this.a;
        hxfVarArr[0].b((measuredWidth - pm.M(120.0f)) - this.d, pm.M(120.0f) - this.r);
        hxfVarArr[1].b((measuredWidth - pm.M(180.0f)) - this.e, pm.M(150.0f) - this.s);
        hxfVarArr[2].b((measuredWidth - pm.M(150.0f)) - this.f, pm.M(185.0f) - this.w);
        hxfVarArr[3].b((measuredWidth - pm.M(176.0f)) - this.h, pm.M(240.0f) - this.x);
        hxfVarArr[4].b((measuredWidth - pm.M(130.0f)) - this.n, pm.M(265.0f) - this.y);
        for (hxf hxfVar : hxfVarArr) {
            hxfVar.a(canvas);
        }
        hxf[] hxfVarArr2 = this.b;
        hxfVarArr2[0].b(pm.M(50.0f) + measuredWidth + this.d, pm.M(120.0f) - this.r);
        hxfVarArr2[1].b(pm.M(110.0f) + measuredWidth + this.e, pm.M(150.0f) - this.s);
        hxfVarArr2[2].b(pm.M(80.0f) + measuredWidth + this.f, pm.M(185.0f) - this.w);
        hxfVarArr2[3].b(pm.M(106.0f) + measuredWidth + this.h, pm.M(240.0f) - this.x);
        hxfVarArr2[4].b(pm.M(60.0f) + measuredWidth + this.n, pm.M(265.0f) - this.y);
        for (hxf hxfVar2 : hxfVarArr2) {
            hxfVar2.a(canvas);
        }
        int alpha = ksfVar.b().getAlpha();
        Paint paint = this.M;
        paint.setAlpha(255);
        canvas.saveLayer(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint, 31);
        ksfVar.b().setAlpha(255);
        canvas.drawRect(rect, ksfVar.b());
        ksfVar.b().setAlpha(alpha);
        if (ksfVar.e) {
            int alpha2 = ((Paint) ksfVar.d.a).getAlpha();
            ((Paint) ksfVar.d.a).setAlpha(255);
            canvas.drawRect(rect, (Paint) ksfVar.d.a);
            ((Paint) ksfVar.d.a).setAlpha(alpha2);
        }
        canvas.restore();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        hxf[] hxfVarArr;
        hxf[] hxfVarArr2;
        super.onLayout(z, i, i2, i3, i4);
        if (this.O) {
            for (hxf hxfVar : this.a) {
                int measuredWidth = getMeasuredWidth();
                getMeasuredHeight();
                hxfVar.o = measuredWidth;
                hxfVar.k.invalidate();
            }
            for (hxf hxfVar2 : this.b) {
                int measuredWidth2 = getMeasuredWidth();
                getMeasuredHeight();
                hxfVar2.o = measuredWidth2;
                hxfVar2.k.invalidate();
            }
        }
    }

    public void setState(boolean z) {
        this.K = z;
        invalidate();
    }
}
