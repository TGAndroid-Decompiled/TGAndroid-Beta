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
public final class vsc extends View {
    public boolean E;
    public boolean F;
    public int G;
    public boolean H;
    public final lpc I;
    public final Paint J;
    public final Rect K;
    public final boolean L;
    public final iuc[] a;
    public final iuc[] b;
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

    public vsc(Activity activity, TLRPC.User user, lpc lpcVar) {
        super(activity);
        Paint paint = new Paint(1);
        this.J = paint;
        this.K = new Rect();
        boolean e = fc6.e(512);
        this.L = e;
        this.I = lpcVar;
        if (!e) {
            return;
        }
        this.a = new iuc[]{new iuc(user, this, ol.M(32.0f)), new iuc(user, this, ol.M(28.0f)), new iuc(user, this, ol.M(35.0f)), new iuc(user, this, ol.M(28.0f)), new iuc(user, this, ol.M(26.0f))};
        this.b = new iuc[]{new iuc(user, this, ol.M(32.0f)), new iuc(user, this, ol.M(28.0f)), new iuc(user, this, ol.M(35.0f)), new iuc(user, this, ol.M(28.0f)), new iuc(user, this, ol.M(26.0f))};
        lpcVar.a(this);
        setLayerType(2, null);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    @Override
    public final void onAttachedToWindow() {
        iuc[] iucVarArr;
        iuc[] iucVarArr2;
        super.onAttachedToWindow();
        if (this.L) {
            for (iuc iucVar : this.a) {
                bm bmVar = iucVar.a;
                if (bmVar != null) {
                    bmVar.a();
                    ValueAnimator valueAnimator = iucVar.b;
                    if (valueAnimator != null) {
                        valueAnimator.start();
                    }
                }
            }
            for (iuc iucVar2 : this.b) {
                bm bmVar2 = iucVar2.a;
                if (bmVar2 != null) {
                    bmVar2.a();
                    ValueAnimator valueAnimator2 = iucVar2.b;
                    if (valueAnimator2 != null) {
                        valueAnimator2.start();
                    }
                }
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        iuc[] iucVarArr;
        iuc[] iucVarArr2;
        super.onDetachedFromWindow();
        if (this.L) {
            for (iuc iucVar : this.a) {
                bm bmVar = iucVar.a;
                if (bmVar != null) {
                    ValueAnimator valueAnimator = iucVar.b;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        iucVar.b = null;
                    }
                    bmVar.b();
                }
            }
            for (iuc iucVar2 : this.b) {
                bm bmVar2 = iucVar2.a;
                if (bmVar2 != null) {
                    ValueAnimator valueAnimator2 = iucVar2.b;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                        iucVar2.b = null;
                    }
                    bmVar2.b();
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
        lpc lpcVar = this.I;
        lpcVar.d(x, y);
        int measuredWidth = getMeasuredWidth() / 2;
        iuc[] iucVarArr = this.a;
        iucVarArr[0].b((measuredWidth - ol.M(120.0f)) - this.d, ol.M(120.0f) - this.r);
        iucVarArr[1].b((measuredWidth - ol.M(180.0f)) - this.e, ol.M(150.0f) - this.s);
        iucVarArr[2].b((measuredWidth - ol.M(150.0f)) - this.f, ol.M(185.0f) - this.w);
        iucVarArr[3].b((measuredWidth - ol.M(176.0f)) - this.h, ol.M(240.0f) - this.x);
        iucVarArr[4].b((measuredWidth - ol.M(130.0f)) - this.n, ol.M(265.0f) - this.y);
        for (iuc iucVar : iucVarArr) {
            iucVar.a(canvas);
        }
        iuc[] iucVarArr2 = this.b;
        iucVarArr2[0].b(ol.M(50.0f) + measuredWidth + this.d, ol.M(120.0f) - this.r);
        iucVarArr2[1].b(ol.M(110.0f) + measuredWidth + this.e, ol.M(150.0f) - this.s);
        iucVarArr2[2].b(ol.M(80.0f) + measuredWidth + this.f, ol.M(185.0f) - this.w);
        iucVarArr2[3].b(ol.M(106.0f) + measuredWidth + this.h, ol.M(240.0f) - this.x);
        iucVarArr2[4].b(ol.M(60.0f) + measuredWidth + this.n, ol.M(265.0f) - this.y);
        for (iuc iucVar2 : iucVarArr2) {
            iucVar2.a(canvas);
        }
        int alpha = lpcVar.b().getAlpha();
        Paint paint = this.J;
        paint.setAlpha(255);
        canvas.saveLayer(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint, 31);
        lpcVar.b().setAlpha(255);
        canvas.drawRect(rect, lpcVar.b());
        lpcVar.b().setAlpha(alpha);
        if (lpcVar.e) {
            int alpha2 = ((Paint) lpcVar.d.a).getAlpha();
            ((Paint) lpcVar.d.a).setAlpha(255);
            canvas.drawRect(rect, (Paint) lpcVar.d.a);
            ((Paint) lpcVar.d.a).setAlpha(alpha2);
        }
        canvas.restore();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        iuc[] iucVarArr;
        iuc[] iucVarArr2;
        super.onLayout(z, i, i2, i3, i4);
        if (this.L) {
            for (iuc iucVar : this.a) {
                int measuredWidth = getMeasuredWidth();
                getMeasuredHeight();
                iucVar.o = measuredWidth;
                iucVar.k.invalidate();
            }
            for (iuc iucVar2 : this.b) {
                int measuredWidth2 = getMeasuredWidth();
                getMeasuredHeight();
                iucVar2.o = measuredWidth2;
                iucVar2.k.invalidate();
            }
        }
    }

    public void setState(boolean z) {
        this.H = z;
        invalidate();
    }
}
