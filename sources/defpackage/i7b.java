package defpackage;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class i7b {
    public int a;
    public final RectF b = new RectF();
    public final um c;
    public final um d;
    public final um e;
    public LinearGradient f;
    public final Matrix g;
    public final Paint h;
    public final boolean i;
    public long j;
    public final ImageReceiver k;
    public final pc0 l;
    public final pc0 m;
    public asb n;
    public asb o;
    public boolean p;
    public final u51 q;
    public int r;
    public Drawable s;
    public Drawable t;
    public asb u;
    public int v;
    public final j7b w;

    public i7b(j7b j7bVar, boolean z, long j) {
        String str;
        this.w = j7bVar;
        j63 j63Var = j63.h;
        this.c = new um(j7bVar, 0L, 600L, j63Var);
        this.d = new um(j7bVar, 0L, 200L, j63Var);
        this.e = new um(j7bVar, 0L, 350L, j63Var);
        this.f = null;
        this.g = new Matrix();
        this.h = new Paint(1);
        ImageReceiver imageReceiver = new ImageReceiver(j7bVar);
        this.k = imageReceiver;
        pc0 pc0Var = new pc0((hvb) null);
        this.l = pc0Var;
        pc0 pc0Var2 = new pc0((hvb) null);
        this.m = pc0Var2;
        this.q = new u51(j7bVar);
        this.i = z;
        this.j = j;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        k7b k7bVar = j7bVar.w;
        if (i >= 0) {
            TLRPC.User X1 = kh7.s1(k7bVar.i1).X1(Long.valueOf(j));
            str = bjc.l(X1);
            pc0Var.q(X1);
            imageReceiver.U(X1, pc0Var, null);
        } else {
            TLRPC.Chat M0 = kh7.s1(k7bVar.i1).M0(Long.valueOf(-j));
            if (M0 == null) {
                str = "";
            } else {
                str = M0.title;
            }
            pc0Var.p(M0);
            imageReceiver.U(M0, pc0Var, null);
        }
        imageReceiver.q0(pl.M(56.0f));
        imageReceiver.I();
        imageReceiver.B0 = true;
        pc0Var2.f(21);
        pc0Var2.g(lvb.v0(lvb.c8, k7bVar.h1));
        this.n = new asb(str, 12.0f, null);
    }

    public final void a(Canvas canvas) {
        float f;
        float f2;
        float f3;
        boolean z = false;
        float e = this.c.e(false, this.a);
        int i = this.a;
        j7b j7bVar = this.w;
        if (i >= 0 && i < j7bVar.d.size()) {
            z = true;
        }
        float d = this.d.d(z);
        canvas.save();
        float width = (j7bVar.getWidth() - pl.M(80.0f)) / Math.max(1.0f, j7bVar.n);
        float M = ((j7bVar.n - (e + 0.5f)) * width) + pl.M(40.0f);
        float M2 = pl.M(40.0f);
        float f4 = width / 2.0f;
        this.b.set(M - f4, M2 - pl.M(50.0f), f4 + M, pl.M(50.0f) + M2);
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
                imageReceiver.i0(M - (pl.M(56.0f) / 2.0f), M2 - (pl.M(56.0f) / 2.0f), pl.M(56.0f), pl.M(56.0f));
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
                int M3 = i2 - (pl.M(56.0f) / 2);
                int i3 = (int) M2;
                int M4 = i3 - (pl.M(56.0f) / 2);
                int M5 = (pl.M(56.0f) / 2) + i2;
                int M6 = (pl.M(56.0f) / 2) + i3;
                pc0 pc0Var = this.m;
                pc0Var.setBounds(M3, M4, M5, M6);
                pc0Var.y = (int) (d * f3 * d2);
                pc0Var.draw(canvas);
                pc0Var.y = 255;
            }
        } else {
            f = 40.0f;
            f2 = 2.0f;
            f3 = 255.0f;
        }
        RectF rectF = pl.P;
        rectF.set((M - (this.o.c / f2)) - pl.M(5.66f), (pl.M(23.0f) + M2) - (pl.M(16.0f) / f2), (this.o.c / f2) + M + pl.M(5.66f), (pl.M(16.0f) / f2) + pl.M(23.0f) + M2);
        canvas.drawRoundRect(rectF, rectF.height() / f2, rectF.height() / f2, j7bVar.f);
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
        asb asbVar = this.o;
        asbVar.c(M - (asbVar.c / f2), pl.M(23.0f) + M2, d, -1, canvas);
        asb asbVar2 = this.n;
        asbVar2.p = width - pl.M(4.0f);
        asbVar2.c(M - (this.n.j() / f2), pl.M(42.0f) + M2, d, lvb.v0(lvb.G6, j7bVar.w.h1), canvas);
        if (this.v > 0) {
            int i5 = (int) M;
            int i6 = (int) M2;
            this.t.setBounds(i5 - pl.M(12.0f), i6 - pl.M(f), pl.M(12.0f) + i5, i6 - pl.M(16.0f));
            this.s.setBounds(i5 - pl.M(12.0f), i6 - pl.M(f), pl.M(12.0f) + i5, i6 - pl.M(16.0f));
            this.t.setAlpha(i4);
            this.s.setAlpha(i4);
            this.t.draw(canvas);
            this.s.draw(canvas);
            asb asbVar3 = this.u;
            asbVar3.c(M - (asbVar3.c / f2), M2 - pl.M(27.0f), d, -1, canvas);
        }
        canvas.restore();
    }

    public final void b(long j) {
        long j2;
        boolean z;
        String str;
        String str2;
        j7b j7bVar = this.w;
        k7b k7bVar = j7bVar.w;
        if (this.i) {
            if (this.p) {
                j2 = 2666000;
            } else if (this.j == nic.h(k7bVar.i1).e()) {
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
                    j = nic.h(k7bVar.i1).e();
                }
                this.j = j;
                if (this.p) {
                    str2 = ag6.M0(2131744646, null);
                } else {
                    int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    ImageReceiver imageReceiver = this.k;
                    pc0 pc0Var = this.l;
                    if (i2 >= 0) {
                        TLRPC.User X1 = kh7.s1(k7bVar.i1).X1(Long.valueOf(this.j));
                        str = bjc.l(X1);
                        pc0Var.q(X1);
                        imageReceiver.U(X1, pc0Var, null);
                    } else {
                        TLRPC.Chat M0 = kh7.s1(k7bVar.i1).M0(Long.valueOf(-this.j));
                        if (M0 == null) {
                            str = "";
                        } else {
                            str = M0.title;
                        }
                        pc0Var.p(M0);
                        imageReceiver.U(M0, pc0Var, null);
                    }
                    str2 = str;
                }
                this.n = new asb(str2, 12.0f, null);
                j7bVar.invalidate();
            }
        }
    }
}
