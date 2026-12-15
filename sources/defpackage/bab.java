package defpackage;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class bab {
    public int a;
    public final RectF b = new RectF();
    public final gn c;
    public final gn d;
    public final gn e;
    public LinearGradient f;
    public final Matrix g;
    public final Paint h;
    public final boolean i;
    public long j;
    public final ImageReceiver k;
    public final ad0 l;
    public final ad0 m;
    public xub n;
    public xub o;
    public boolean p;
    public final e61 q;
    public int r;
    public Drawable s;
    public Drawable t;
    public xub u;
    public int v;
    public final cab w;

    public bab(cab cabVar, boolean z, long j) {
        String str;
        this.w = cabVar;
        f73 f73Var = f73.h;
        this.c = new gn(cabVar, 0L, 600L, f73Var);
        this.d = new gn(cabVar, 0L, 200L, f73Var);
        this.e = new gn(cabVar, 0L, 350L, f73Var);
        this.f = null;
        this.g = new Matrix();
        this.h = new Paint(1);
        ImageReceiver imageReceiver = new ImageReceiver(cabVar);
        this.k = imageReceiver;
        ad0 ad0Var = new ad0((cyb) null);
        this.l = ad0Var;
        ad0 ad0Var2 = new ad0((cyb) null);
        this.m = ad0Var2;
        this.q = new e61(cabVar);
        this.i = z;
        this.j = j;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        dab dabVar = cabVar.w;
        if (i >= 0) {
            TLRPC.User X1 = oj7.s1(dabVar.i1).X1(Long.valueOf(j));
            str = wlc.l(X1);
            ad0Var.q(X1);
            imageReceiver.U(X1, ad0Var, null);
        } else {
            TLRPC.Chat M0 = oj7.s1(dabVar.i1).M0(Long.valueOf(-j));
            if (M0 == null) {
                str = "";
            } else {
                str = M0.title;
            }
            ad0Var.p(M0);
            imageReceiver.U(M0, ad0Var, null);
        }
        imageReceiver.q0(bm.M(56.0f));
        imageReceiver.I();
        imageReceiver.B0 = true;
        ad0Var2.f(21);
        ad0Var2.g(gyb.u0(gyb.W7, dabVar.h1));
        this.n = new xub(str, 12.0f, null);
    }

    public final void a(Canvas canvas) {
        float f;
        float f2;
        float f3;
        boolean z = false;
        float e = this.c.e(false, this.a);
        int i = this.a;
        cab cabVar = this.w;
        if (i >= 0 && i < cabVar.d.size()) {
            z = true;
        }
        float d = this.d.d(z);
        canvas.save();
        float width = (cabVar.getWidth() - bm.M(80.0f)) / Math.max(1.0f, cabVar.n);
        float M = ((cabVar.n - (e + 0.5f)) * width) + bm.M(40.0f);
        float M2 = bm.M(40.0f);
        float f4 = width / 2.0f;
        this.b.set(M - f4, M2 - bm.M(50.0f), f4 + M, bm.M(50.0f) + M2);
        float f5 = (0.3f * d) + 0.7f;
        canvas.scale(f5, f5, M, M2);
        float a = this.q.a(0.04f);
        canvas.scale(a, a, M, M2);
        if (d > 0.0f) {
            float d2 = this.e.d(this.p);
            if (d2 < 1.0f) {
                f3 = 255.0f;
                f = 40.0f;
                f2 = 2.0f;
                ImageReceiver imageReceiver = this.k;
                imageReceiver.i0(M - (bm.M(56.0f) / 2.0f), M2 - (bm.M(56.0f) / 2.0f), bm.M(56.0f), bm.M(56.0f));
                imageReceiver.setAlpha(d);
                imageReceiver.h(canvas, null);
                imageReceiver.setAlpha(1.0f);
            } else {
                f = 40.0f;
                f2 = 2.0f;
                f3 = 255.0f;
            }
            if (d2 > 0.0f) {
                int i2 = (int) M;
                int M3 = i2 - (bm.M(56.0f) / 2);
                int i3 = (int) M2;
                int M4 = i3 - (bm.M(56.0f) / 2);
                int M5 = (bm.M(56.0f) / 2) + i2;
                int M6 = (bm.M(56.0f) / 2) + i3;
                ad0 ad0Var = this.m;
                ad0Var.setBounds(M3, M4, M5, M6);
                ad0Var.y = (int) (d * f3 * d2);
                ad0Var.draw(canvas);
                ad0Var.y = 255;
            }
        } else {
            f = 40.0f;
            f2 = 2.0f;
            f3 = 255.0f;
        }
        RectF rectF = bm.P;
        rectF.set((M - (this.o.c / f2)) - bm.M(5.66f), (bm.M(23.0f) + M2) - (bm.M(16.0f) / f2), (this.o.c / f2) + M + bm.M(5.66f), (bm.M(16.0f) / f2) + bm.M(23.0f) + M2);
        canvas.drawRoundRect(rectF, rectF.height() / f2, rectF.height() / f2, cabVar.f);
        int i4 = (int) (d * f3);
        Paint paint = this.h;
        paint.setAlpha(i4);
        if (this.f != null) {
            Matrix matrix = this.g;
            matrix.reset();
            matrix.postTranslate(0.0f, rectF.top);
            this.f.setLocalMatrix(matrix);
        }
        canvas.drawRoundRect(rectF, rectF.height() / f2, rectF.height() / f2, paint);
        xub xubVar = this.o;
        xubVar.c(M - (xubVar.c / f2), bm.M(23.0f) + M2, d, -1, canvas);
        xub xubVar2 = this.n;
        xubVar2.p = width - bm.M(4.0f);
        xubVar2.c(M - (this.n.j() / f2), bm.M(42.0f) + M2, d, gyb.u0(gyb.A6, cabVar.w.h1), canvas);
        if (this.v > 0) {
            int i5 = (int) M;
            int i6 = (int) M2;
            this.t.setBounds(i5 - bm.M(12.0f), i6 - bm.M(f), bm.M(12.0f) + i5, i6 - bm.M(16.0f));
            this.s.setBounds(i5 - bm.M(12.0f), i6 - bm.M(f), bm.M(12.0f) + i5, i6 - bm.M(16.0f));
            this.t.setAlpha(i4);
            this.s.setAlpha(i4);
            this.t.draw(canvas);
            this.s.draw(canvas);
            xub xubVar3 = this.u;
            xubVar3.c(M - (xubVar3.c / f2), M2 - bm.M(27.0f), d, -1, canvas);
        }
        canvas.restore();
    }

    public final void b(long j) {
        long j2;
        boolean z;
        String str;
        String str2;
        cab cabVar = this.w;
        dab dabVar = cabVar.w;
        if (this.i) {
            if (this.p) {
                j2 = 2666000;
            } else if (this.j == ilc.h(dabVar.i1).e()) {
                j2 = 0;
            } else {
                j2 = this.j;
            }
            if (j2 != j) {
                int i = (j > 2666000L ? 1 : (j == 2666000L ? 0 : -1));
                if (i == 0) {
                    z = true;
                } else {
                    z = false;
                }
                this.p = z;
                if (j == 0 || i == 0) {
                    j = ilc.h(dabVar.i1).e();
                }
                this.j = j;
                if (this.p) {
                    str2 = ki6.M0(2131744608, null);
                } else {
                    int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    ImageReceiver imageReceiver = this.k;
                    ad0 ad0Var = this.l;
                    if (i2 >= 0) {
                        TLRPC.User X1 = oj7.s1(dabVar.i1).X1(Long.valueOf(this.j));
                        str = wlc.l(X1);
                        ad0Var.q(X1);
                        imageReceiver.U(X1, ad0Var, null);
                    } else {
                        TLRPC.Chat M0 = oj7.s1(dabVar.i1).M0(Long.valueOf(-this.j));
                        if (M0 == null) {
                            str = "";
                        } else {
                            str = M0.title;
                        }
                        ad0Var.p(M0);
                        imageReceiver.U(M0, ad0Var, null);
                    }
                    str2 = str;
                }
                this.n = new xub(str2, 12.0f, null);
                cabVar.invalidate();
            }
        }
    }
}
