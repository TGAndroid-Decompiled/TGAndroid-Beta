package defpackage;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class n8b {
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
    public final zc0 l;
    public final zc0 m;
    public dtb n;
    public dtb o;
    public boolean p;
    public final e61 q;
    public int r;
    public Drawable s;
    public Drawable t;
    public dtb u;
    public int v;
    public final o8b w;

    public n8b(o8b o8bVar, boolean z, long j) {
        String str;
        this.w = o8bVar;
        t63 t63Var = t63.h;
        this.c = new gn(o8bVar, 0L, 600L, t63Var);
        this.d = new gn(o8bVar, 0L, 200L, t63Var);
        this.e = new gn(o8bVar, 0L, 350L, t63Var);
        this.f = null;
        this.g = new Matrix();
        this.h = new Paint(1);
        ImageReceiver imageReceiver = new ImageReceiver(o8bVar);
        this.k = imageReceiver;
        zc0 zc0Var = new zc0((iwb) null);
        this.l = zc0Var;
        zc0 zc0Var2 = new zc0((iwb) null);
        this.m = zc0Var2;
        this.q = new e61(o8bVar);
        this.i = z;
        this.j = j;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        p8b p8bVar = o8bVar.w;
        if (i >= 0) {
            TLRPC.User X1 = xi7.s1(p8bVar.i1).X1(Long.valueOf(j));
            str = bkc.l(X1);
            zc0Var.q(X1);
            imageReceiver.U(X1, zc0Var, null);
        } else {
            TLRPC.Chat M0 = xi7.s1(p8bVar.i1).M0(Long.valueOf(-j));
            if (M0 == null) {
                str = "";
            } else {
                str = M0.title;
            }
            zc0Var.p(M0);
            imageReceiver.U(M0, zc0Var, null);
        }
        imageReceiver.q0(bm.M(56.0f));
        imageReceiver.I();
        imageReceiver.B0 = true;
        zc0Var2.f(21);
        zc0Var2.g(nwb.w0(nwb.c8, p8bVar.h1));
        this.n = new dtb(str, 12.0f, null);
    }

    public final void a(Canvas canvas) {
        float f;
        float f2;
        float f3;
        boolean z = false;
        float e = this.c.e(false, this.a);
        int i = this.a;
        o8b o8bVar = this.w;
        if (i >= 0 && i < o8bVar.d.size()) {
            z = true;
        }
        float d = this.d.d(z);
        canvas.save();
        float width = (o8bVar.getWidth() - bm.M(80.0f)) / Math.max(1.0f, o8bVar.n);
        float M = ((o8bVar.n - (e + 0.5f)) * width) + bm.M(40.0f);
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
        RectF rectF = bm.P;
        rectF.set((M - (this.o.c / f2)) - bm.M(5.66f), (bm.M(23.0f) + M2) - (bm.M(16.0f) / f2), (this.o.c / f2) + M + bm.M(5.66f), (bm.M(16.0f) / f2) + bm.M(23.0f) + M2);
        canvas.drawRoundRect(rectF, rectF.height() / f2, rectF.height() / f2, o8bVar.f);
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
        dtb dtbVar = this.o;
        dtbVar.c(M - (dtbVar.c / f2), bm.M(23.0f) + M2, d, -1, canvas);
        dtb dtbVar2 = this.n;
        dtbVar2.p = width - bm.M(4.0f);
        dtbVar2.c(M - (this.n.j() / f2), bm.M(42.0f) + M2, d, nwb.w0(nwb.G6, o8bVar.w.h1), canvas);
        if (this.v > 0) {
            int i5 = (int) M;
            int i6 = (int) M2;
            this.t.setBounds(i5 - bm.M(12.0f), i6 - bm.M(f), bm.M(12.0f) + i5, i6 - bm.M(16.0f));
            this.s.setBounds(i5 - bm.M(12.0f), i6 - bm.M(f), bm.M(12.0f) + i5, i6 - bm.M(16.0f));
            this.t.setAlpha(i4);
            this.s.setAlpha(i4);
            this.t.draw(canvas);
            this.s.draw(canvas);
            dtb dtbVar3 = this.u;
            dtbVar3.c(M - (dtbVar3.c / f2), M2 - bm.M(27.0f), d, -1, canvas);
        }
        canvas.restore();
    }

    public final void b(long j) {
        long j2;
        boolean z;
        String str;
        String str2;
        o8b o8bVar = this.w;
        p8b p8bVar = o8bVar.w;
        if (this.i) {
            if (this.p) {
                j2 = 2666000;
            } else if (this.j == njc.h(p8bVar.i1).e()) {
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
                    j = njc.h(p8bVar.i1).e();
                }
                this.j = j;
                if (this.p) {
                    str2 = kh6.M0(2131744638, null);
                } else {
                    int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    ImageReceiver imageReceiver = this.k;
                    zc0 zc0Var = this.l;
                    if (i2 >= 0) {
                        TLRPC.User X1 = xi7.s1(p8bVar.i1).X1(Long.valueOf(this.j));
                        str = bkc.l(X1);
                        zc0Var.q(X1);
                        imageReceiver.U(X1, zc0Var, null);
                    } else {
                        TLRPC.Chat M0 = xi7.s1(p8bVar.i1).M0(Long.valueOf(-this.j));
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
                this.n = new dtb(str2, 12.0f, null);
                o8bVar.invalidate();
            }
        }
    }
}
