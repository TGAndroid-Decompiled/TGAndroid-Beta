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
public final class luc extends View {
    public boolean E;
    public boolean F;
    public int G;
    public boolean H;
    public final brc I;
    public final Paint J;
    public final Rect K;
    public final boolean L;
    public final yvc[] a;
    public final yvc[] b;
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

    public luc(Activity activity, TLRPC.User user, brc brcVar) {
        super(activity);
        Paint paint = new Paint(1);
        this.J = paint;
        this.K = new Rect();
        boolean e = rc6.e(512);
        this.L = e;
        this.I = brcVar;
        if (!e) {
            return;
        }
        this.a = new yvc[]{new yvc(user, this, pl.M(32.0f)), new yvc(user, this, pl.M(28.0f)), new yvc(user, this, pl.M(35.0f)), new yvc(user, this, pl.M(28.0f)), new yvc(user, this, pl.M(26.0f))};
        this.b = new yvc[]{new yvc(user, this, pl.M(32.0f)), new yvc(user, this, pl.M(28.0f)), new yvc(user, this, pl.M(35.0f)), new yvc(user, this, pl.M(28.0f)), new yvc(user, this, pl.M(26.0f))};
        brcVar.a(this);
        setLayerType(2, null);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    @Override
    public final void onAttachedToWindow() {
        yvc[] yvcVarArr;
        yvc[] yvcVarArr2;
        super.onAttachedToWindow();
        if (this.L) {
            for (yvc yvcVar : this.a) {
                cm cmVar = yvcVar.a;
                if (cmVar != null) {
                    cmVar.a();
                    ValueAnimator valueAnimator = yvcVar.b;
                    if (valueAnimator != null) {
                        valueAnimator.start();
                    }
                }
            }
            for (yvc yvcVar2 : this.b) {
                cm cmVar2 = yvcVar2.a;
                if (cmVar2 != null) {
                    cmVar2.a();
                    ValueAnimator valueAnimator2 = yvcVar2.b;
                    if (valueAnimator2 != null) {
                        valueAnimator2.start();
                    }
                }
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        yvc[] yvcVarArr;
        yvc[] yvcVarArr2;
        super.onDetachedFromWindow();
        if (this.L) {
            for (yvc yvcVar : this.a) {
                cm cmVar = yvcVar.a;
                if (cmVar != null) {
                    ValueAnimator valueAnimator = yvcVar.b;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        yvcVar.b = null;
                    }
                    cmVar.b();
                }
            }
            for (yvc yvcVar2 : this.b) {
                cm cmVar2 = yvcVar2.a;
                if (cmVar2 != null) {
                    ValueAnimator valueAnimator2 = yvcVar2.b;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                        yvcVar2.b = null;
                    }
                    cmVar2.b();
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
        brc brcVar = this.I;
        brcVar.d(x, y);
        int measuredWidth = getMeasuredWidth() / 2;
        yvc[] yvcVarArr = this.a;
        yvcVarArr[0].b((measuredWidth - pl.M(120.0f)) - this.d, pl.M(120.0f) - this.r);
        yvcVarArr[1].b((measuredWidth - pl.M(180.0f)) - this.e, pl.M(150.0f) - this.s);
        yvcVarArr[2].b((measuredWidth - pl.M(150.0f)) - this.f, pl.M(185.0f) - this.w);
        yvcVarArr[3].b((measuredWidth - pl.M(176.0f)) - this.h, pl.M(240.0f) - this.x);
        yvcVarArr[4].b((measuredWidth - pl.M(130.0f)) - this.n, pl.M(265.0f) - this.y);
        for (yvc yvcVar : yvcVarArr) {
            yvcVar.a(canvas);
        }
        yvc[] yvcVarArr2 = this.b;
        yvcVarArr2[0].b(pl.M(50.0f) + measuredWidth + this.d, pl.M(120.0f) - this.r);
        yvcVarArr2[1].b(pl.M(110.0f) + measuredWidth + this.e, pl.M(150.0f) - this.s);
        yvcVarArr2[2].b(pl.M(80.0f) + measuredWidth + this.f, pl.M(185.0f) - this.w);
        yvcVarArr2[3].b(pl.M(106.0f) + measuredWidth + this.h, pl.M(240.0f) - this.x);
        yvcVarArr2[4].b(pl.M(60.0f) + measuredWidth + this.n, pl.M(265.0f) - this.y);
        for (yvc yvcVar2 : yvcVarArr2) {
            yvcVar2.a(canvas);
        }
        int alpha = brcVar.b().getAlpha();
        Paint paint = this.J;
        paint.setAlpha(255);
        canvas.saveLayer(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint, 31);
        brcVar.b().setAlpha(255);
        canvas.drawRect(rect, brcVar.b());
        brcVar.b().setAlpha(alpha);
        if (brcVar.e) {
            int alpha2 = ((Paint) brcVar.d.a).getAlpha();
            ((Paint) brcVar.d.a).setAlpha(255);
            canvas.drawRect(rect, (Paint) brcVar.d.a);
            ((Paint) brcVar.d.a).setAlpha(alpha2);
        }
        canvas.restore();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        yvc[] yvcVarArr;
        yvc[] yvcVarArr2;
        super.onLayout(z, i, i2, i3, i4);
        if (this.L) {
            for (yvc yvcVar : this.a) {
                int measuredWidth = getMeasuredWidth();
                getMeasuredHeight();
                yvcVar.o = measuredWidth;
                yvcVar.k.invalidate();
            }
            for (yvc yvcVar2 : this.b) {
                int measuredWidth2 = getMeasuredWidth();
                getMeasuredHeight();
                yvcVar2.o = measuredWidth2;
                yvcVar2.k.invalidate();
            }
        }
    }

    public void setState(boolean z) {
        this.H = z;
        invalidate();
    }
}
