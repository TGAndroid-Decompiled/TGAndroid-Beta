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
public final class jte extends View {
    public boolean H;
    public boolean I;
    public int J;
    public boolean K;
    public final upe L;
    public final Paint M;
    public final Rect N;
    public final boolean O;
    public final yue[] a;
    public final yue[] b;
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

    public jte(Activity activity, TLRPC.User user, upe upeVar) {
        super(activity);
        Paint paint = new Paint(1);
        this.M = paint;
        this.N = new Rect();
        boolean e = il6.e(512);
        this.O = e;
        this.L = upeVar;
        if (!e) {
            return;
        }
        this.a = new yue[]{new yue(user, this, an.M(32.0f)), new yue(user, this, an.M(28.0f)), new yue(user, this, an.M(35.0f)), new yue(user, this, an.M(28.0f)), new yue(user, this, an.M(26.0f))};
        this.b = new yue[]{new yue(user, this, an.M(32.0f)), new yue(user, this, an.M(28.0f)), new yue(user, this, an.M(35.0f)), new yue(user, this, an.M(28.0f)), new yue(user, this, an.M(26.0f))};
        upeVar.a(this);
        setLayerType(2, null);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    @Override
    public final void onAttachedToWindow() {
        yue[] yueVarArr;
        yue[] yueVarArr2;
        super.onAttachedToWindow();
        if (this.O) {
            for (yue yueVar : this.a) {
                nn nnVar = yueVar.a;
                if (nnVar != null) {
                    nnVar.a();
                    ValueAnimator valueAnimator = yueVar.b;
                    if (valueAnimator != null) {
                        valueAnimator.start();
                    }
                }
            }
            for (yue yueVar2 : this.b) {
                nn nnVar2 = yueVar2.a;
                if (nnVar2 != null) {
                    nnVar2.a();
                    ValueAnimator valueAnimator2 = yueVar2.b;
                    if (valueAnimator2 != null) {
                        valueAnimator2.start();
                    }
                }
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        yue[] yueVarArr;
        yue[] yueVarArr2;
        super.onDetachedFromWindow();
        if (this.O) {
            for (yue yueVar : this.a) {
                nn nnVar = yueVar.a;
                if (nnVar != null) {
                    ValueAnimator valueAnimator = yueVar.b;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        yueVar.b = null;
                    }
                    nnVar.b();
                }
            }
            for (yue yueVar2 : this.b) {
                nn nnVar2 = yueVar2.a;
                if (nnVar2 != null) {
                    ValueAnimator valueAnimator2 = yueVar2.b;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                        yueVar2.b = null;
                    }
                    nnVar2.b();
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
        upe upeVar = this.L;
        upeVar.d(x, y);
        int measuredWidth = getMeasuredWidth() / 2;
        yue[] yueVarArr = this.a;
        yueVarArr[0].b((measuredWidth - an.M(120.0f)) - this.d, an.M(120.0f) - this.r);
        yueVarArr[1].b((measuredWidth - an.M(180.0f)) - this.e, an.M(150.0f) - this.s);
        yueVarArr[2].b((measuredWidth - an.M(150.0f)) - this.f, an.M(185.0f) - this.w);
        yueVarArr[3].b((measuredWidth - an.M(176.0f)) - this.h, an.M(240.0f) - this.x);
        yueVarArr[4].b((measuredWidth - an.M(130.0f)) - this.n, an.M(265.0f) - this.y);
        for (yue yueVar : yueVarArr) {
            yueVar.a(canvas);
        }
        yue[] yueVarArr2 = this.b;
        yueVarArr2[0].b(an.M(50.0f) + measuredWidth + this.d, an.M(120.0f) - this.r);
        yueVarArr2[1].b(an.M(110.0f) + measuredWidth + this.e, an.M(150.0f) - this.s);
        yueVarArr2[2].b(an.M(80.0f) + measuredWidth + this.f, an.M(185.0f) - this.w);
        yueVarArr2[3].b(an.M(106.0f) + measuredWidth + this.h, an.M(240.0f) - this.x);
        yueVarArr2[4].b(an.M(60.0f) + measuredWidth + this.n, an.M(265.0f) - this.y);
        for (yue yueVar2 : yueVarArr2) {
            yueVar2.a(canvas);
        }
        int alpha = upeVar.b().getAlpha();
        Paint paint = this.M;
        paint.setAlpha(255);
        canvas.saveLayer(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint, 31);
        upeVar.b().setAlpha(255);
        canvas.drawRect(rect, upeVar.b());
        upeVar.b().setAlpha(alpha);
        if (upeVar.e) {
            int alpha2 = ((Paint) upeVar.d.a).getAlpha();
            ((Paint) upeVar.d.a).setAlpha(255);
            canvas.drawRect(rect, (Paint) upeVar.d.a);
            ((Paint) upeVar.d.a).setAlpha(alpha2);
        }
        canvas.restore();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        yue[] yueVarArr;
        yue[] yueVarArr2;
        super.onLayout(z, i, i2, i3, i4);
        if (this.O) {
            for (yue yueVar : this.a) {
                int measuredWidth = getMeasuredWidth();
                getMeasuredHeight();
                yueVar.o = measuredWidth;
                yueVar.k.invalidate();
            }
            for (yue yueVar2 : this.b) {
                int measuredWidth2 = getMeasuredWidth();
                getMeasuredHeight();
                yueVar2.o = measuredWidth2;
                yueVar2.k.invalidate();
            }
        }
    }

    public void setState(boolean z) {
        this.K = z;
        invalidate();
    }
}
