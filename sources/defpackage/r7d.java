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
public final class r7d extends View {
    public boolean H;
    public boolean I;
    public int J;
    public boolean K;
    public final e4d L;
    public final Paint M;
    public final Rect N;
    public final boolean O;
    public final f9d[] a;
    public final f9d[] b;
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

    public r7d(Activity activity, TLRPC.User user, e4d e4dVar) {
        super(activity);
        Paint paint = new Paint(1);
        this.M = paint;
        this.N = new Rect();
        boolean e = fk6.e(512);
        this.O = e;
        this.L = e4dVar;
        if (!e) {
            return;
        }
        this.a = new f9d[]{new f9d(user, this, cm.M(32.0f)), new f9d(user, this, cm.M(28.0f)), new f9d(user, this, cm.M(35.0f)), new f9d(user, this, cm.M(28.0f)), new f9d(user, this, cm.M(26.0f))};
        this.b = new f9d[]{new f9d(user, this, cm.M(32.0f)), new f9d(user, this, cm.M(28.0f)), new f9d(user, this, cm.M(35.0f)), new f9d(user, this, cm.M(28.0f)), new f9d(user, this, cm.M(26.0f))};
        e4dVar.a(this);
        setLayerType(2, null);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    @Override
    public final void onAttachedToWindow() {
        f9d[] f9dVarArr;
        f9d[] f9dVarArr2;
        super.onAttachedToWindow();
        if (this.O) {
            for (f9d f9dVar : this.a) {
                pm pmVar = f9dVar.a;
                if (pmVar != null) {
                    pmVar.a();
                    ValueAnimator valueAnimator = f9dVar.b;
                    if (valueAnimator != null) {
                        valueAnimator.start();
                    }
                }
            }
            for (f9d f9dVar2 : this.b) {
                pm pmVar2 = f9dVar2.a;
                if (pmVar2 != null) {
                    pmVar2.a();
                    ValueAnimator valueAnimator2 = f9dVar2.b;
                    if (valueAnimator2 != null) {
                        valueAnimator2.start();
                    }
                }
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        f9d[] f9dVarArr;
        f9d[] f9dVarArr2;
        super.onDetachedFromWindow();
        if (this.O) {
            for (f9d f9dVar : this.a) {
                pm pmVar = f9dVar.a;
                if (pmVar != null) {
                    ValueAnimator valueAnimator = f9dVar.b;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        f9dVar.b = null;
                    }
                    pmVar.b();
                }
            }
            for (f9d f9dVar2 : this.b) {
                pm pmVar2 = f9dVar2.a;
                if (pmVar2 != null) {
                    ValueAnimator valueAnimator2 = f9dVar2.b;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                        f9dVar2.b = null;
                    }
                    pmVar2.b();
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
        e4d e4dVar = this.L;
        e4dVar.d(x, y);
        int measuredWidth = getMeasuredWidth() / 2;
        f9d[] f9dVarArr = this.a;
        f9dVarArr[0].b((measuredWidth - cm.M(120.0f)) - this.d, cm.M(120.0f) - this.r);
        f9dVarArr[1].b((measuredWidth - cm.M(180.0f)) - this.e, cm.M(150.0f) - this.s);
        f9dVarArr[2].b((measuredWidth - cm.M(150.0f)) - this.f, cm.M(185.0f) - this.w);
        f9dVarArr[3].b((measuredWidth - cm.M(176.0f)) - this.h, cm.M(240.0f) - this.x);
        f9dVarArr[4].b((measuredWidth - cm.M(130.0f)) - this.n, cm.M(265.0f) - this.y);
        for (f9d f9dVar : f9dVarArr) {
            f9dVar.a(canvas);
        }
        f9d[] f9dVarArr2 = this.b;
        f9dVarArr2[0].b(cm.M(50.0f) + measuredWidth + this.d, cm.M(120.0f) - this.r);
        f9dVarArr2[1].b(cm.M(110.0f) + measuredWidth + this.e, cm.M(150.0f) - this.s);
        f9dVarArr2[2].b(cm.M(80.0f) + measuredWidth + this.f, cm.M(185.0f) - this.w);
        f9dVarArr2[3].b(cm.M(106.0f) + measuredWidth + this.h, cm.M(240.0f) - this.x);
        f9dVarArr2[4].b(cm.M(60.0f) + measuredWidth + this.n, cm.M(265.0f) - this.y);
        for (f9d f9dVar2 : f9dVarArr2) {
            f9dVar2.a(canvas);
        }
        int alpha = e4dVar.b().getAlpha();
        Paint paint = this.M;
        paint.setAlpha(255);
        canvas.saveLayer(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint, 31);
        e4dVar.b().setAlpha(255);
        canvas.drawRect(rect, e4dVar.b());
        e4dVar.b().setAlpha(alpha);
        if (e4dVar.e) {
            int alpha2 = ((Paint) e4dVar.d.a).getAlpha();
            ((Paint) e4dVar.d.a).setAlpha(255);
            canvas.drawRect(rect, (Paint) e4dVar.d.a);
            ((Paint) e4dVar.d.a).setAlpha(alpha2);
        }
        canvas.restore();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        f9d[] f9dVarArr;
        f9d[] f9dVarArr2;
        super.onLayout(z, i, i2, i3, i4);
        if (this.O) {
            for (f9d f9dVar : this.a) {
                int measuredWidth = getMeasuredWidth();
                getMeasuredHeight();
                f9dVar.o = measuredWidth;
                f9dVar.k.invalidate();
            }
            for (f9d f9dVar2 : this.b) {
                int measuredWidth2 = getMeasuredWidth();
                getMeasuredHeight();
                f9dVar2.o = measuredWidth2;
                f9dVar2.k.invalidate();
            }
        }
    }

    public void setState(boolean z) {
        this.K = z;
        invalidate();
    }
}
