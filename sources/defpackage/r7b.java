package defpackage;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class r7b {
    public int a;
    public final RectF b = new RectF();
    public final zm c;
    public final zm d;
    public final zm e;
    public LinearGradient f;
    public final Matrix g;
    public final Paint h;
    public final boolean i;
    public long j;
    public final ImageReceiver k;
    public final uc0 l;
    public final uc0 m;
    public hsb n;
    public hsb o;
    public boolean p;
    public final z51 q;
    public int r;
    public Drawable s;
    public Drawable t;
    public hsb u;
    public int v;
    public final s7b w;

    public r7b(s7b s7bVar, boolean z, long j) {
        String str;
        this.w = s7bVar;
        n63 n63Var = n63.h;
        this.c = new zm(s7bVar, 0L, 600L, n63Var);
        this.d = new zm(s7bVar, 0L, 200L, n63Var);
        this.e = new zm(s7bVar, 0L, 350L, n63Var);
        this.f = null;
        this.g = new Matrix();
        this.h = new Paint(1);
        ImageReceiver imageReceiver = new ImageReceiver(s7bVar);
        this.k = imageReceiver;
        uc0 uc0Var = new uc0((nvb) null);
        this.l = uc0Var;
        uc0 uc0Var2 = new uc0((nvb) null);
        this.m = uc0Var2;
        this.q = new z51(s7bVar);
        this.i = z;
        this.j = j;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        t7b t7bVar = s7bVar.w;
        if (i >= 0) {
            TLRPC.User X1 = qh7.s1(t7bVar.i1).X1(Long.valueOf(j));
            str = ijc.l(X1);
            uc0Var.q(X1);
            imageReceiver.U(X1, uc0Var, null);
        } else {
            TLRPC.Chat M0 = qh7.s1(t7bVar.i1).M0(Long.valueOf(-j));
            if (M0 == null) {
                str = "";
            } else {
                str = M0.title;
            }
            uc0Var.p(M0);
            imageReceiver.U(M0, uc0Var, null);
        }
        imageReceiver.q0(ul.M(56.0f));
        imageReceiver.I();
        imageReceiver.B0 = true;
        uc0Var2.f(21);
        uc0Var2.g(svb.w0(svb.c8, t7bVar.h1));
        this.n = new hsb(str, 12.0f, null);
    }

    public final void a(Canvas canvas) {
        float f;
        float f2;
        float f3;
        boolean z = false;
        float e = this.c.e(false, this.a);
        int i = this.a;
        s7b s7bVar = this.w;
        if (i >= 0 && i < s7bVar.d.size()) {
            z = true;
        }
        float d = this.d.d(z);
        canvas.save();
        float width = (s7bVar.getWidth() - ul.M(80.0f)) / Math.max(1.0f, s7bVar.n);
        float M = ((s7bVar.n - (e + 0.5f)) * width) + ul.M(40.0f);
        float M2 = ul.M(40.0f);
        float f4 = width / 2.0f;
        this.b.set(M - f4, M2 - ul.M(50.0f), f4 + M, ul.M(50.0f) + M2);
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
                imageReceiver.i0(M - (ul.M(56.0f) / 2.0f), M2 - (ul.M(56.0f) / 2.0f), ul.M(56.0f), ul.M(56.0f));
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
                int M3 = i2 - (ul.M(56.0f) / 2);
                int i3 = (int) M2;
                int M4 = i3 - (ul.M(56.0f) / 2);
                int M5 = (ul.M(56.0f) / 2) + i2;
                int M6 = (ul.M(56.0f) / 2) + i3;
                uc0 uc0Var = this.m;
                uc0Var.setBounds(M3, M4, M5, M6);
                uc0Var.y = (int) (d * f3 * d2);
                uc0Var.draw(canvas);
                uc0Var.y = 255;
            }
        } else {
            f = 40.0f;
            f2 = 2.0f;
            f3 = 255.0f;
        }
        RectF rectF = ul.P;
        rectF.set((M - (this.o.c / f2)) - ul.M(5.66f), (ul.M(23.0f) + M2) - (ul.M(16.0f) / f2), (this.o.c / f2) + M + ul.M(5.66f), (ul.M(16.0f) / f2) + ul.M(23.0f) + M2);
        canvas.drawRoundRect(rectF, rectF.height() / f2, rectF.height() / f2, s7bVar.f);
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
        hsb hsbVar = this.o;
        hsbVar.c(M - (hsbVar.c / f2), ul.M(23.0f) + M2, d, -1, canvas);
        hsb hsbVar2 = this.n;
        hsbVar2.p = width - ul.M(4.0f);
        hsbVar2.c(M - (this.n.j() / f2), ul.M(42.0f) + M2, d, svb.w0(svb.G6, s7bVar.w.h1), canvas);
        if (this.v > 0) {
            int i5 = (int) M;
            int i6 = (int) M2;
            this.t.setBounds(i5 - ul.M(12.0f), i6 - ul.M(f), ul.M(12.0f) + i5, i6 - ul.M(16.0f));
            this.s.setBounds(i5 - ul.M(12.0f), i6 - ul.M(f), ul.M(12.0f) + i5, i6 - ul.M(16.0f));
            this.t.setAlpha(i4);
            this.s.setAlpha(i4);
            this.t.draw(canvas);
            this.s.draw(canvas);
            hsb hsbVar3 = this.u;
            hsbVar3.c(M - (hsbVar3.c / f2), M2 - ul.M(27.0f), d, -1, canvas);
        }
        canvas.restore();
    }

    public final void b(long j) {
        long j2;
        boolean z;
        String str;
        String str2;
        s7b s7bVar = this.w;
        t7b t7bVar = s7bVar.w;
        if (this.i) {
            if (this.p) {
                j2 = 2666000;
            } else if (this.j == uic.h(t7bVar.i1).e()) {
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
                    j = uic.h(t7bVar.i1).e();
                }
                this.j = j;
                if (this.p) {
                    str2 = fg6.M0(2131744647, null);
                } else {
                    int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    ImageReceiver imageReceiver = this.k;
                    uc0 uc0Var = this.l;
                    if (i2 >= 0) {
                        TLRPC.User X1 = qh7.s1(t7bVar.i1).X1(Long.valueOf(this.j));
                        str = ijc.l(X1);
                        uc0Var.q(X1);
                        imageReceiver.U(X1, uc0Var, null);
                    } else {
                        TLRPC.Chat M0 = qh7.s1(t7bVar.i1).M0(Long.valueOf(-this.j));
                        if (M0 == null) {
                            str = "";
                        } else {
                            str = M0.title;
                        }
                        uc0Var.p(M0);
                        imageReceiver.U(M0, uc0Var, null);
                    }
                    str2 = str;
                }
                this.n = new hsb(str2, 12.0f, null);
                s7bVar.invalidate();
            }
        }
    }
}
