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
public final class bsc extends View {
    public boolean E;
    public boolean F;
    public int G;
    public boolean H;
    public final roc I;
    public final Paint J;
    public final Rect K;
    public final boolean L;
    public final otc[] a;
    public final otc[] b;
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

    public bsc(Activity activity, TLRPC.User user, roc rocVar) {
        super(activity);
        Paint paint = new Paint(1);
        this.J = paint;
        this.K = new Rect();
        boolean e = mb6.e(512);
        this.L = e;
        this.I = rocVar;
        if (!e) {
            return;
        }
        this.a = new otc[]{new otc(user, this, gl.M(32.0f)), new otc(user, this, gl.M(28.0f)), new otc(user, this, gl.M(35.0f)), new otc(user, this, gl.M(28.0f)), new otc(user, this, gl.M(26.0f))};
        this.b = new otc[]{new otc(user, this, gl.M(32.0f)), new otc(user, this, gl.M(28.0f)), new otc(user, this, gl.M(35.0f)), new otc(user, this, gl.M(28.0f)), new otc(user, this, gl.M(26.0f))};
        rocVar.a(this);
        setLayerType(2, null);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    @Override
    public final void onAttachedToWindow() {
        otc[] otcVarArr;
        otc[] otcVarArr2;
        super.onAttachedToWindow();
        if (this.L) {
            for (otc otcVar : this.a) {
                tl tlVar = otcVar.a;
                if (tlVar != null) {
                    tlVar.a();
                    ValueAnimator valueAnimator = otcVar.b;
                    if (valueAnimator != null) {
                        valueAnimator.start();
                    }
                }
            }
            for (otc otcVar2 : this.b) {
                tl tlVar2 = otcVar2.a;
                if (tlVar2 != null) {
                    tlVar2.a();
                    ValueAnimator valueAnimator2 = otcVar2.b;
                    if (valueAnimator2 != null) {
                        valueAnimator2.start();
                    }
                }
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        otc[] otcVarArr;
        otc[] otcVarArr2;
        super.onDetachedFromWindow();
        if (this.L) {
            for (otc otcVar : this.a) {
                tl tlVar = otcVar.a;
                if (tlVar != null) {
                    ValueAnimator valueAnimator = otcVar.b;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        otcVar.b = null;
                    }
                    tlVar.b();
                }
            }
            for (otc otcVar2 : this.b) {
                tl tlVar2 = otcVar2.a;
                if (tlVar2 != null) {
                    ValueAnimator valueAnimator2 = otcVar2.b;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                        otcVar2.b = null;
                    }
                    tlVar2.b();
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
        roc rocVar = this.I;
        rocVar.d(x, y);
        int measuredWidth = getMeasuredWidth() / 2;
        otc[] otcVarArr = this.a;
        otcVarArr[0].b((measuredWidth - gl.M(120.0f)) - this.d, gl.M(120.0f) - this.r);
        otcVarArr[1].b((measuredWidth - gl.M(180.0f)) - this.e, gl.M(150.0f) - this.s);
        otcVarArr[2].b((measuredWidth - gl.M(150.0f)) - this.f, gl.M(185.0f) - this.w);
        otcVarArr[3].b((measuredWidth - gl.M(176.0f)) - this.h, gl.M(240.0f) - this.x);
        otcVarArr[4].b((measuredWidth - gl.M(130.0f)) - this.n, gl.M(265.0f) - this.y);
        for (otc otcVar : otcVarArr) {
            otcVar.a(canvas);
        }
        otc[] otcVarArr2 = this.b;
        otcVarArr2[0].b(gl.M(50.0f) + measuredWidth + this.d, gl.M(120.0f) - this.r);
        otcVarArr2[1].b(gl.M(110.0f) + measuredWidth + this.e, gl.M(150.0f) - this.s);
        otcVarArr2[2].b(gl.M(80.0f) + measuredWidth + this.f, gl.M(185.0f) - this.w);
        otcVarArr2[3].b(gl.M(106.0f) + measuredWidth + this.h, gl.M(240.0f) - this.x);
        otcVarArr2[4].b(gl.M(60.0f) + measuredWidth + this.n, gl.M(265.0f) - this.y);
        for (otc otcVar2 : otcVarArr2) {
            otcVar2.a(canvas);
        }
        int alpha = rocVar.b().getAlpha();
        Paint paint = this.J;
        paint.setAlpha(255);
        canvas.saveLayer(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint, 31);
        rocVar.b().setAlpha(255);
        canvas.drawRect(rect, rocVar.b());
        rocVar.b().setAlpha(alpha);
        if (rocVar.e) {
            int alpha2 = ((Paint) rocVar.d.a).getAlpha();
            ((Paint) rocVar.d.a).setAlpha(255);
            canvas.drawRect(rect, (Paint) rocVar.d.a);
            ((Paint) rocVar.d.a).setAlpha(alpha2);
        }
        canvas.restore();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        otc[] otcVarArr;
        otc[] otcVarArr2;
        super.onLayout(z, i, i2, i3, i4);
        if (this.L) {
            for (otc otcVar : this.a) {
                int measuredWidth = getMeasuredWidth();
                getMeasuredHeight();
                otcVar.o = measuredWidth;
                otcVar.k.invalidate();
            }
            for (otc otcVar2 : this.b) {
                int measuredWidth2 = getMeasuredWidth();
                getMeasuredHeight();
                otcVar2.o = measuredWidth2;
                otcVar2.k.invalidate();
            }
        }
    }

    public void setState(boolean z) {
        this.H = z;
        invalidate();
    }
}
