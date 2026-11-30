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
public final class mpc extends View {
    public boolean E;
    public boolean F;
    public int G;
    public boolean H;
    public final bmc I;
    public final Paint J;
    public final Rect K;
    public final boolean L;
    public final zqc[] a;
    public final zqc[] b;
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

    public mpc(Activity activity, TLRPC.User user, bmc bmcVar) {
        super(activity);
        Paint paint = new Paint(1);
        this.J = paint;
        this.K = new Rect();
        boolean e = l96.e(512);
        this.L = e;
        this.I = bmcVar;
        if (!e) {
            return;
        }
        this.a = new zqc[]{new zqc(user, this, gl.M(32.0f)), new zqc(user, this, gl.M(28.0f)), new zqc(user, this, gl.M(35.0f)), new zqc(user, this, gl.M(28.0f)), new zqc(user, this, gl.M(26.0f))};
        this.b = new zqc[]{new zqc(user, this, gl.M(32.0f)), new zqc(user, this, gl.M(28.0f)), new zqc(user, this, gl.M(35.0f)), new zqc(user, this, gl.M(28.0f)), new zqc(user, this, gl.M(26.0f))};
        bmcVar.a(this);
        setLayerType(2, null);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    @Override
    public final void onAttachedToWindow() {
        zqc[] zqcVarArr;
        zqc[] zqcVarArr2;
        super.onAttachedToWindow();
        if (this.L) {
            for (zqc zqcVar : this.a) {
                tl tlVar = zqcVar.a;
                if (tlVar != null) {
                    tlVar.a();
                    ValueAnimator valueAnimator = zqcVar.b;
                    if (valueAnimator != null) {
                        valueAnimator.start();
                    }
                }
            }
            for (zqc zqcVar2 : this.b) {
                tl tlVar2 = zqcVar2.a;
                if (tlVar2 != null) {
                    tlVar2.a();
                    ValueAnimator valueAnimator2 = zqcVar2.b;
                    if (valueAnimator2 != null) {
                        valueAnimator2.start();
                    }
                }
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        zqc[] zqcVarArr;
        zqc[] zqcVarArr2;
        super.onDetachedFromWindow();
        if (this.L) {
            for (zqc zqcVar : this.a) {
                tl tlVar = zqcVar.a;
                if (tlVar != null) {
                    ValueAnimator valueAnimator = zqcVar.b;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        zqcVar.b = null;
                    }
                    tlVar.b();
                }
            }
            for (zqc zqcVar2 : this.b) {
                tl tlVar2 = zqcVar2.a;
                if (tlVar2 != null) {
                    ValueAnimator valueAnimator2 = zqcVar2.b;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                        zqcVar2.b = null;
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
        bmc bmcVar = this.I;
        bmcVar.d(x, y);
        int measuredWidth = getMeasuredWidth() / 2;
        zqc[] zqcVarArr = this.a;
        zqcVarArr[0].b((measuredWidth - gl.M(120.0f)) - this.d, gl.M(120.0f) - this.r);
        zqcVarArr[1].b((measuredWidth - gl.M(180.0f)) - this.e, gl.M(150.0f) - this.s);
        zqcVarArr[2].b((measuredWidth - gl.M(150.0f)) - this.f, gl.M(185.0f) - this.w);
        zqcVarArr[3].b((measuredWidth - gl.M(176.0f)) - this.h, gl.M(240.0f) - this.x);
        zqcVarArr[4].b((measuredWidth - gl.M(130.0f)) - this.n, gl.M(265.0f) - this.y);
        for (zqc zqcVar : zqcVarArr) {
            zqcVar.a(canvas);
        }
        zqc[] zqcVarArr2 = this.b;
        zqcVarArr2[0].b(gl.M(50.0f) + measuredWidth + this.d, gl.M(120.0f) - this.r);
        zqcVarArr2[1].b(gl.M(110.0f) + measuredWidth + this.e, gl.M(150.0f) - this.s);
        zqcVarArr2[2].b(gl.M(80.0f) + measuredWidth + this.f, gl.M(185.0f) - this.w);
        zqcVarArr2[3].b(gl.M(106.0f) + measuredWidth + this.h, gl.M(240.0f) - this.x);
        zqcVarArr2[4].b(gl.M(60.0f) + measuredWidth + this.n, gl.M(265.0f) - this.y);
        for (zqc zqcVar2 : zqcVarArr2) {
            zqcVar2.a(canvas);
        }
        int alpha = bmcVar.b().getAlpha();
        Paint paint = this.J;
        paint.setAlpha(255);
        canvas.saveLayer(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint, 31);
        bmcVar.b().setAlpha(255);
        canvas.drawRect(rect, bmcVar.b());
        bmcVar.b().setAlpha(alpha);
        if (bmcVar.e) {
            int alpha2 = ((Paint) bmcVar.d.a).getAlpha();
            ((Paint) bmcVar.d.a).setAlpha(255);
            canvas.drawRect(rect, (Paint) bmcVar.d.a);
            ((Paint) bmcVar.d.a).setAlpha(alpha2);
        }
        canvas.restore();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        zqc[] zqcVarArr;
        zqc[] zqcVarArr2;
        super.onLayout(z, i, i2, i3, i4);
        if (this.L) {
            for (zqc zqcVar : this.a) {
                int measuredWidth = getMeasuredWidth();
                getMeasuredHeight();
                zqcVar.o = measuredWidth;
                zqcVar.k.invalidate();
            }
            for (zqc zqcVar2 : this.b) {
                int measuredWidth2 = getMeasuredWidth();
                getMeasuredHeight();
                zqcVar2.o = measuredWidth2;
                zqcVar2.k.invalidate();
            }
        }
    }

    public void setState(boolean z) {
        this.H = z;
        invalidate();
    }
}
