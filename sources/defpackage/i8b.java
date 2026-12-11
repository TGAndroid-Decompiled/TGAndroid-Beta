package defpackage;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class i8b {
    public int a;
    public final RectF b = new RectF();
    public final fn c;
    public final fn d;
    public final fn e;
    public LinearGradient f;
    public final Matrix g;
    public final Paint h;
    public final boolean i;
    public long j;
    public final ImageReceiver k;
    public final zc0 l;
    public final zc0 m;
    public ysb n;
    public ysb o;
    public boolean p;
    public final e61 q;
    public int r;
    public Drawable s;
    public Drawable t;
    public ysb u;
    public int v;
    public final j8b w;

    public i8b(j8b j8bVar, boolean z, long j) {
        String str;
        this.w = j8bVar;
        r63 r63Var = r63.h;
        this.c = new fn(j8bVar, 0L, 600L, r63Var);
        this.d = new fn(j8bVar, 0L, 200L, r63Var);
        this.e = new fn(j8bVar, 0L, 350L, r63Var);
        this.f = null;
        this.g = new Matrix();
        this.h = new Paint(1);
        ImageReceiver imageReceiver = new ImageReceiver(j8bVar);
        this.k = imageReceiver;
        zc0 zc0Var = new zc0((ewb) null);
        this.l = zc0Var;
        zc0 zc0Var2 = new zc0((ewb) null);
        this.m = zc0Var2;
        this.q = new e61(j8bVar);
        this.i = z;
        this.j = j;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        k8b k8bVar = j8bVar.w;
        if (i >= 0) {
            TLRPC.User X1 = li7.s1(k8bVar.i1).X1(Long.valueOf(j));
            str = rjc.l(X1);
            zc0Var.q(X1);
            imageReceiver.U(X1, zc0Var, null);
        } else {
            TLRPC.Chat M0 = li7.s1(k8bVar.i1).M0(Long.valueOf(-j));
            if (M0 == null) {
                str = "";
            } else {
                str = M0.title;
            }
            zc0Var.p(M0);
            imageReceiver.U(M0, zc0Var, null);
        }
        imageReceiver.q0(am.M(56.0f));
        imageReceiver.I();
        imageReceiver.B0 = true;
        zc0Var2.f(21);
        zc0Var2.g(jwb.w0(jwb.c8, k8bVar.h1));
        this.n = new ysb(str, 12.0f, null);
    }

    public final void a(Canvas canvas) {
        float f;
        float f2;
        float f3;
        boolean z = false;
        float e = this.c.e(false, this.a);
        int i = this.a;
        j8b j8bVar = this.w;
        if (i >= 0 && i < j8bVar.d.size()) {
            z = true;
        }
        float d = this.d.d(z);
        canvas.save();
        float width = (j8bVar.getWidth() - am.M(80.0f)) / Math.max(1.0f, j8bVar.n);
        float M = ((j8bVar.n - (e + 0.5f)) * width) + am.M(40.0f);
        float M2 = am.M(40.0f);
        float f4 = width / 2.0f;
        this.b.set(M - f4, M2 - am.M(50.0f), f4 + M, am.M(50.0f) + M2);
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
                imageReceiver.i0(M - (am.M(56.0f) / 2.0f), M2 - (am.M(56.0f) / 2.0f), am.M(56.0f), am.M(56.0f));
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
                int M3 = i2 - (am.M(56.0f) / 2);
                int i3 = (int) M2;
                int M4 = i3 - (am.M(56.0f) / 2);
                int M5 = (am.M(56.0f) / 2) + i2;
                int M6 = (am.M(56.0f) / 2) + i3;
                zc0 zc0Var = this.m;
                zc0Var.setBounds(M3, M4, M5, M6);
                zc0Var.y = (int) (d * f3 * d2);
                zc0Var.draw(canvas);
                zc0Var.y = 255;
            }
        } else {
            f = 40.0f;
            f2 = 2.0f;
            f3 = 255.0f;
        }
        RectF rectF = am.P;
        rectF.set((M - (this.o.c / f2)) - am.M(5.66f), (am.M(23.0f) + M2) - (am.M(16.0f) / f2), (this.o.c / f2) + M + am.M(5.66f), (am.M(16.0f) / f2) + am.M(23.0f) + M2);
        canvas.drawRoundRect(rectF, rectF.height() / f2, rectF.height() / f2, j8bVar.f);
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
        ysb ysbVar = this.o;
        ysbVar.c(M - (ysbVar.c / f2), am.M(23.0f) + M2, d, -1, canvas);
        ysb ysbVar2 = this.n;
        ysbVar2.p = width - am.M(4.0f);
        ysbVar2.c(M - (this.n.j() / f2), am.M(42.0f) + M2, d, jwb.w0(jwb.G6, j8bVar.w.h1), canvas);
        if (this.v > 0) {
            int i5 = (int) M;
            int i6 = (int) M2;
            this.t.setBounds(i5 - am.M(12.0f), i6 - am.M(f), am.M(12.0f) + i5, i6 - am.M(16.0f));
            this.s.setBounds(i5 - am.M(12.0f), i6 - am.M(f), am.M(12.0f) + i5, i6 - am.M(16.0f));
            this.t.setAlpha(i4);
            this.s.setAlpha(i4);
            this.t.draw(canvas);
            this.s.draw(canvas);
            ysb ysbVar3 = this.u;
            ysbVar3.c(M - (ysbVar3.c / f2), M2 - am.M(27.0f), d, -1, canvas);
        }
        canvas.restore();
    }

    public final void b(long j) {
        long j2;
        boolean z;
        String str;
        String str2;
        j8b j8bVar = this.w;
        k8b k8bVar = j8bVar.w;
        if (this.i) {
            if (this.p) {
                j2 = 2666000;
            } else if (this.j == djc.h(k8bVar.i1).e()) {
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
                    j = djc.h(k8bVar.i1).e();
                }
                this.j = j;
                if (this.p) {
                    str2 = jh6.M0(2131744624, null);
                } else {
                    int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    ImageReceiver imageReceiver = this.k;
                    zc0 zc0Var = this.l;
                    if (i2 >= 0) {
                        TLRPC.User X1 = li7.s1(k8bVar.i1).X1(Long.valueOf(this.j));
                        str = rjc.l(X1);
                        zc0Var.q(X1);
                        imageReceiver.U(X1, zc0Var, null);
                    } else {
                        TLRPC.Chat M0 = li7.s1(k8bVar.i1).M0(Long.valueOf(-this.j));
                        if (M0 == null) {
                            str = "";
                        } else {
                            str = M0.title;
                        }
                        zc0Var.p(M0);
                        imageReceiver.U(M0, zc0Var, null);
                    }
                    str2 = str;
                }
                this.n = new ysb(str2, 12.0f, null);
                j8bVar.invalidate();
            }
        }
    }
}
