package defpackage;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class uhb {
    public int a;
    public final RectF b = new RectF();
    public final hn c;
    public final hn d;
    public final hn e;
    public LinearGradient f;
    public final Matrix g;
    public final Paint h;
    public final boolean i;
    public long j;
    public final ImageReceiver k;
    public final ld0 l;
    public final ld0 m;
    public y2c n;
    public y2c o;
    public boolean p;
    public final v61 q;
    public int r;
    public Drawable s;
    public Drawable t;
    public y2c u;
    public int v;
    public final vhb w;

    public uhb(vhb vhbVar, boolean z, long j) {
        String str;
        this.w = vhbVar;
        i83 i83Var = i83.h;
        this.c = new hn(vhbVar, 0L, 600L, i83Var);
        this.d = new hn(vhbVar, 0L, 200L, i83Var);
        this.e = new hn(vhbVar, 0L, 350L, i83Var);
        this.f = null;
        this.g = new Matrix();
        this.h = new Paint(1);
        ImageReceiver imageReceiver = new ImageReceiver(vhbVar);
        this.k = imageReceiver;
        ld0 ld0Var = new ld0((f6c) null);
        this.l = ld0Var;
        ld0 ld0Var2 = new ld0((f6c) null);
        this.m = ld0Var2;
        this.q = new v61(vhbVar);
        this.i = z;
        this.j = j;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        whb whbVar = vhbVar.w;
        if (i >= 0) {
            TLRPC.User X1 = ep7.s1(whbVar.l1).X1(Long.valueOf(j));
            str = muc.l(X1);
            ld0Var.q(X1);
            imageReceiver.T(X1, ld0Var, null);
        } else {
            TLRPC.Chat M0 = ep7.s1(whbVar.l1).M0(Long.valueOf(-j));
            if (M0 == null) {
                str = "";
            } else {
                str = M0.title;
            }
            ld0Var.p(M0);
            imageReceiver.T(M0, ld0Var, null);
        }
        imageReceiver.p0(cm.M(56.0f));
        imageReceiver.H();
        imageReceiver.E0 = true;
        ld0Var2.f(21);
        ld0Var2.g(j6c.u0(j6c.W7, whbVar.k1));
        this.n = new y2c(str, 12.0f, null);
    }

    public final void a(Canvas canvas) {
        float f;
        float f2;
        float f3;
        boolean z = false;
        float e = this.c.e(false, this.a);
        int i = this.a;
        vhb vhbVar = this.w;
        if (i >= 0 && i < vhbVar.d.size()) {
            z = true;
        }
        float d = this.d.d(z);
        canvas.save();
        float width = (vhbVar.getWidth() - cm.M(80.0f)) / Math.max(1.0f, vhbVar.n);
        float M = ((vhbVar.n - (e + 0.5f)) * width) + cm.M(40.0f);
        float M2 = cm.M(40.0f);
        float f4 = width / 2.0f;
        this.b.set(M - f4, M2 - cm.M(50.0f), f4 + M, cm.M(50.0f) + M2);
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
                imageReceiver.h0(M - (cm.M(56.0f) / 2.0f), M2 - (cm.M(56.0f) / 2.0f), cm.M(56.0f), cm.M(56.0f));
                imageReceiver.setAlpha(d);
                imageReceiver.g(canvas);
                imageReceiver.setAlpha(1.0f);
            } else {
                f = 40.0f;
                f2 = 2.0f;
                f3 = 255.0f;
            }
            if (d2 > 0.0f) {
                int i2 = (int) M;
                int M3 = i2 - (cm.M(56.0f) / 2);
                int i3 = (int) M2;
                int M4 = i3 - (cm.M(56.0f) / 2);
                int M5 = (cm.M(56.0f) / 2) + i2;
                int M6 = (cm.M(56.0f) / 2) + i3;
                ld0 ld0Var = this.m;
                ld0Var.setBounds(M3, M4, M5, M6);
                ld0Var.y = (int) (d * f3 * d2);
                ld0Var.draw(canvas);
                ld0Var.y = 255;
            }
        } else {
            f = 40.0f;
            f2 = 2.0f;
            f3 = 255.0f;
        }
        RectF rectF = cm.P;
        rectF.set((M - (this.o.c / f2)) - cm.M(5.66f), (cm.M(23.0f) + M2) - (cm.M(16.0f) / f2), (this.o.c / f2) + M + cm.M(5.66f), (cm.M(16.0f) / f2) + cm.M(23.0f) + M2);
        canvas.drawRoundRect(rectF, rectF.height() / f2, rectF.height() / f2, vhbVar.f);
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
        y2c y2cVar = this.o;
        y2cVar.c(M - (y2cVar.c / f2), cm.M(23.0f) + M2, d, -1, canvas);
        y2c y2cVar2 = this.n;
        y2cVar2.p = width - cm.M(4.0f);
        y2cVar2.c(M - (this.n.j() / f2), cm.M(42.0f) + M2, d, j6c.u0(j6c.A6, vhbVar.w.k1), canvas);
        if (this.v > 0) {
            int i5 = (int) M;
            int i6 = (int) M2;
            this.t.setBounds(i5 - cm.M(12.0f), i6 - cm.M(f), cm.M(12.0f) + i5, i6 - cm.M(16.0f));
            this.s.setBounds(i5 - cm.M(12.0f), i6 - cm.M(f), cm.M(12.0f) + i5, i6 - cm.M(16.0f));
            this.t.setAlpha(i4);
            this.s.setAlpha(i4);
            this.t.draw(canvas);
            this.s.draw(canvas);
            y2c y2cVar3 = this.u;
            y2cVar3.c(M - (y2cVar3.c / f2), M2 - cm.M(27.0f), d, -1, canvas);
        }
        canvas.restore();
    }

    public final void b(long j) {
        long j2;
        boolean z;
        String str;
        String str2;
        vhb vhbVar = this.w;
        whb whbVar = vhbVar.w;
        if (this.i) {
            if (this.p) {
                j2 = 2666000;
            } else if (this.j == ztc.h(whbVar.l1).e()) {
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
                    j = ztc.h(whbVar.l1).e();
                }
                this.j = j;
                if (this.p) {
                    str2 = on6.M0(2131744572, null);
                } else {
                    int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    ImageReceiver imageReceiver = this.k;
                    ld0 ld0Var = this.l;
                    if (i2 >= 0) {
                        TLRPC.User X1 = ep7.s1(whbVar.l1).X1(Long.valueOf(this.j));
                        str = muc.l(X1);
                        ld0Var.q(X1);
                        imageReceiver.T(X1, ld0Var, null);
                    } else {
                        TLRPC.Chat M0 = ep7.s1(whbVar.l1).M0(Long.valueOf(-this.j));
                        if (M0 == null) {
                            str = "";
                        } else {
                            str = M0.title;
                        }
                        ld0Var.p(M0);
                        imageReceiver.T(M0, ld0Var, null);
                    }
                    str2 = str;
                }
                this.n = new y2c(str2, 12.0f, null);
                vhbVar.invalidate();
            }
        }
    }
}
