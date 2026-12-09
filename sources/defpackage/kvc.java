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
public final class kvc extends View {
    public boolean E;
    public boolean F;
    public int G;
    public boolean H;
    public final bsc I;
    public final Paint J;
    public final Rect K;
    public final boolean L;
    public final zwc[] a;
    public final zwc[] b;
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

    public kvc(Activity activity, TLRPC.User user, bsc bscVar) {
        super(activity);
        Paint paint = new Paint(1);
        this.J = paint;
        this.K = new Rect();
        boolean e = be6.e(512);
        this.L = e;
        this.I = bscVar;
        if (!e) {
            return;
        }
        this.a = new zwc[]{new zwc(user, this, bm.M(32.0f)), new zwc(user, this, bm.M(28.0f)), new zwc(user, this, bm.M(35.0f)), new zwc(user, this, bm.M(28.0f)), new zwc(user, this, bm.M(26.0f))};
        this.b = new zwc[]{new zwc(user, this, bm.M(32.0f)), new zwc(user, this, bm.M(28.0f)), new zwc(user, this, bm.M(35.0f)), new zwc(user, this, bm.M(28.0f)), new zwc(user, this, bm.M(26.0f))};
        bscVar.a(this);
        setLayerType(2, null);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    @Override
    public final void onAttachedToWindow() {
        zwc[] zwcVarArr;
        zwc[] zwcVarArr2;
        super.onAttachedToWindow();
        if (this.L) {
            for (zwc zwcVar : this.a) {
                om omVar = zwcVar.a;
                if (omVar != null) {
                    omVar.a();
                    ValueAnimator valueAnimator = zwcVar.b;
                    if (valueAnimator != null) {
                        valueAnimator.start();
                    }
                }
            }
            for (zwc zwcVar2 : this.b) {
                om omVar2 = zwcVar2.a;
                if (omVar2 != null) {
                    omVar2.a();
                    ValueAnimator valueAnimator2 = zwcVar2.b;
                    if (valueAnimator2 != null) {
                        valueAnimator2.start();
                    }
                }
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        zwc[] zwcVarArr;
        zwc[] zwcVarArr2;
        super.onDetachedFromWindow();
        if (this.L) {
            for (zwc zwcVar : this.a) {
                om omVar = zwcVar.a;
                if (omVar != null) {
                    ValueAnimator valueAnimator = zwcVar.b;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        zwcVar.b = null;
                    }
                    omVar.b();
                }
            }
            for (zwc zwcVar2 : this.b) {
                om omVar2 = zwcVar2.a;
                if (omVar2 != null) {
                    ValueAnimator valueAnimator2 = zwcVar2.b;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                        zwcVar2.b = null;
                    }
                    omVar2.b();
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
        bsc bscVar = this.I;
        bscVar.d(x, y);
        int measuredWidth = getMeasuredWidth() / 2;
        zwc[] zwcVarArr = this.a;
        zwcVarArr[0].b((measuredWidth - bm.M(120.0f)) - this.d, bm.M(120.0f) - this.r);
        zwcVarArr[1].b((measuredWidth - bm.M(180.0f)) - this.e, bm.M(150.0f) - this.s);
        zwcVarArr[2].b((measuredWidth - bm.M(150.0f)) - this.f, bm.M(185.0f) - this.w);
        zwcVarArr[3].b((measuredWidth - bm.M(176.0f)) - this.h, bm.M(240.0f) - this.x);
        zwcVarArr[4].b((measuredWidth - bm.M(130.0f)) - this.n, bm.M(265.0f) - this.y);
        for (zwc zwcVar : zwcVarArr) {
            zwcVar.a(canvas);
        }
        zwc[] zwcVarArr2 = this.b;
        zwcVarArr2[0].b(bm.M(50.0f) + measuredWidth + this.d, bm.M(120.0f) - this.r);
        zwcVarArr2[1].b(bm.M(110.0f) + measuredWidth + this.e, bm.M(150.0f) - this.s);
        zwcVarArr2[2].b(bm.M(80.0f) + measuredWidth + this.f, bm.M(185.0f) - this.w);
        zwcVarArr2[3].b(bm.M(106.0f) + measuredWidth + this.h, bm.M(240.0f) - this.x);
        zwcVarArr2[4].b(bm.M(60.0f) + measuredWidth + this.n, bm.M(265.0f) - this.y);
        for (zwc zwcVar2 : zwcVarArr2) {
            zwcVar2.a(canvas);
        }
        int alpha = bscVar.b().getAlpha();
        Paint paint = this.J;
        paint.setAlpha(255);
        canvas.saveLayer(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint, 31);
        bscVar.b().setAlpha(255);
        canvas.drawRect(rect, bscVar.b());
        bscVar.b().setAlpha(alpha);
        if (bscVar.e) {
            int alpha2 = ((Paint) bscVar.d.a).getAlpha();
            ((Paint) bscVar.d.a).setAlpha(255);
            canvas.drawRect(rect, (Paint) bscVar.d.a);
            ((Paint) bscVar.d.a).setAlpha(alpha2);
        }
        canvas.restore();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        zwc[] zwcVarArr;
        zwc[] zwcVarArr2;
        super.onLayout(z, i, i2, i3, i4);
        if (this.L) {
            for (zwc zwcVar : this.a) {
                int measuredWidth = getMeasuredWidth();
                getMeasuredHeight();
                zwcVar.o = measuredWidth;
                zwcVar.k.invalidate();
            }
            for (zwc zwcVar2 : this.b) {
                int measuredWidth2 = getMeasuredWidth();
                getMeasuredHeight();
                zwcVar2.o = measuredWidth2;
                zwcVar2.k.invalidate();
            }
        }
    }

    public void setState(boolean z) {
        this.H = z;
        invalidate();
    }
}
