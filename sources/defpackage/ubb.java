package defpackage;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class ubb {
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
    public dxb n;
    public dxb o;
    public boolean p;
    public final b61 q;
    public int r;
    public Drawable s;
    public Drawable t;
    public dxb u;
    public int v;
    public final vbb w;

    public ubb(vbb vbbVar, boolean z, long j) {
        String str;
        this.w = vbbVar;
        a73 a73Var = a73.h;
        this.c = new gn(vbbVar, 0L, 600L, a73Var);
        this.d = new gn(vbbVar, 0L, 200L, a73Var);
        this.e = new gn(vbbVar, 0L, 350L, a73Var);
        this.f = null;
        this.g = new Matrix();
        this.h = new Paint(1);
        ImageReceiver imageReceiver = new ImageReceiver(vbbVar);
        this.k = imageReceiver;
        ad0 ad0Var = new ad0((k0c) null);
        this.l = ad0Var;
        ad0 ad0Var2 = new ad0((k0c) null);
        this.m = ad0Var2;
        this.q = new b61(vbbVar);
        this.i = z;
        this.j = j;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        wbb wbbVar = vbbVar.w;
        if (i >= 0) {
            TLRPC.User Z1 = pk7.u1(wbbVar.i1).Z1(Long.valueOf(j));
            str = moc.l(Z1);
            ad0Var.q(Z1);
            imageReceiver.S(Z1, ad0Var, null);
        } else {
            TLRPC.Chat M0 = pk7.u1(wbbVar.i1).M0(Long.valueOf(-j));
            if (M0 == null) {
                str = "";
            } else {
                str = M0.title;
            }
            ad0Var.p(M0);
            imageReceiver.S(M0, ad0Var, null);
        }
        imageReceiver.o0(bm.M(56.0f));
        imageReceiver.H();
        imageReceiver.B0 = true;
        ad0Var2.f(21);
        ad0Var2.g(p0c.u0(p0c.W7, wbbVar.h1));
        this.n = new dxb(str, 12.0f, null);
    }

    public final void a(Canvas canvas) {
        float f;
        float f2;
        float f3;
        boolean z = false;
        float f4 = this.c.f(false, this.a);
        int i = this.a;
        vbb vbbVar = this.w;
        if (i >= 0 && i < vbbVar.d.size()) {
            z = true;
        }
        float e = this.d.e(z);
        canvas.save();
        float width = (vbbVar.getWidth() - bm.M(80.0f)) / Math.max(1.0f, vbbVar.n);
        float M = ((vbbVar.n - (f4 + 0.5f)) * width) + bm.M(40.0f);
        float M2 = bm.M(40.0f);
        float f5 = width / 2.0f;
        this.b.set(M - f5, M2 - bm.M(50.0f), f5 + M, bm.M(50.0f) + M2);
        float f6 = (0.3f * e) + 0.7f;
        canvas.scale(f6, f6, M, M2);
        float a = this.q.a(0.04f);
        canvas.scale(a, a, M, M2);
        if (e > 0.0f) {
            float e2 = this.e.e(this.p);
            if (e2 < 1.0f) {
                f3 = 255.0f;
                f = 40.0f;
                f2 = 2.0f;
                ImageReceiver imageReceiver = this.k;
                imageReceiver.g0(M - (bm.M(56.0f) / 2.0f), M2 - (bm.M(56.0f) / 2.0f), bm.M(56.0f), bm.M(56.0f));
                imageReceiver.setAlpha(e);
                imageReceiver.g(canvas);
                imageReceiver.setAlpha(1.0f);
            } else {
                f = 40.0f;
                f2 = 2.0f;
                f3 = 255.0f;
            }
            if (e2 > 0.0f) {
                int i2 = (int) M;
                int M3 = i2 - (bm.M(56.0f) / 2);
                int i3 = (int) M2;
                int M4 = i3 - (bm.M(56.0f) / 2);
                int M5 = (bm.M(56.0f) / 2) + i2;
                int M6 = (bm.M(56.0f) / 2) + i3;
                ad0 ad0Var = this.m;
                ad0Var.setBounds(M3, M4, M5, M6);
                ad0Var.y = (int) (e * f3 * e2);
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
        canvas.drawRoundRect(rectF, rectF.height() / f2, rectF.height() / f2, vbbVar.f);
        int i4 = (int) (e * f3);
        Paint paint = this.h;
        paint.setAlpha(i4);
        if (this.f != null) {
            Matrix matrix = this.g;
            matrix.reset();
            matrix.postTranslate(0.0f, rectF.top);
            this.f.setLocalMatrix(matrix);
        }
        canvas.drawRoundRect(rectF, rectF.height() / f2, rectF.height() / f2, paint);
        dxb dxbVar = this.o;
        dxbVar.c(M - (dxbVar.c / f2), bm.M(23.0f) + M2, e, -1, canvas);
        dxb dxbVar2 = this.n;
        dxbVar2.p = width - bm.M(4.0f);
        dxbVar2.c(M - (this.n.j() / f2), bm.M(42.0f) + M2, e, p0c.u0(p0c.A6, vbbVar.w.h1), canvas);
        if (this.v > 0) {
            int i5 = (int) M;
            int i6 = (int) M2;
            this.t.setBounds(i5 - bm.M(12.0f), i6 - bm.M(f), bm.M(12.0f) + i5, i6 - bm.M(16.0f));
            this.s.setBounds(i5 - bm.M(12.0f), i6 - bm.M(f), bm.M(12.0f) + i5, i6 - bm.M(16.0f));
            this.t.setAlpha(i4);
            this.s.setAlpha(i4);
            this.t.draw(canvas);
            this.s.draw(canvas);
            dxb dxbVar3 = this.u;
            dxbVar3.c(M - (dxbVar3.c / f2), M2 - bm.M(27.0f), e, -1, canvas);
        }
        canvas.restore();
    }

    public final void b(long j) {
        long j2;
        boolean z;
        String str;
        String str2;
        vbb vbbVar = this.w;
        wbb wbbVar = vbbVar.w;
        if (this.i) {
            if (this.p) {
                j2 = 2666000;
            } else if (this.j == znc.h(wbbVar.i1).e()) {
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
                    j = znc.h(wbbVar.i1).e();
                }
                this.j = j;
                if (this.p) {
                    str2 = wi6.M0(2131744529, null);
                } else {
                    int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    ImageReceiver imageReceiver = this.k;
                    ad0 ad0Var = this.l;
                    if (i2 >= 0) {
                        TLRPC.User Z1 = pk7.u1(wbbVar.i1).Z1(Long.valueOf(this.j));
                        str = moc.l(Z1);
                        ad0Var.q(Z1);
                        imageReceiver.S(Z1, ad0Var, null);
                    } else {
                        TLRPC.Chat M0 = pk7.u1(wbbVar.i1).M0(Long.valueOf(-this.j));
                        if (M0 == null) {
                            str = "";
                        } else {
                            str = M0.title;
                        }
                        ad0Var.p(M0);
                        imageReceiver.S(M0, ad0Var, null);
                    }
                    str2 = str;
                }
                this.n = new dxb(str2, 12.0f, null);
                vbbVar.invalidate();
            }
        }
    }
}
