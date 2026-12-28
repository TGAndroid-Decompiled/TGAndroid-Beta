package defpackage;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class h8b {
    public int a;
    public final RectF b = new RectF();
    public final sn c;
    public final sn d;
    public final sn e;
    public LinearGradient f;
    public final Matrix g;
    public final Paint h;
    public final boolean i;
    public long j;
    public final ImageReceiver k;
    public final sd0 l;
    public final sd0 m;
    public qfe n;
    public qfe o;
    public boolean p;
    public final l61 q;
    public int r;
    public Drawable s;
    public Drawable t;
    public qfe u;
    public int v;
    public final i8b w;

    public h8b(i8b i8bVar, boolean z, long j) {
        String str;
        this.w = i8bVar;
        h63 h63Var = h63.h;
        this.c = new sn(i8bVar, 0L, 600L, h63Var);
        this.d = new sn(i8bVar, 0L, 200L, h63Var);
        this.e = new sn(i8bVar, 0L, 350L, h63Var);
        this.f = null;
        this.g = new Matrix();
        this.h = new Paint(1);
        ImageReceiver imageReceiver = new ImageReceiver(i8bVar);
        this.k = imageReceiver;
        sd0 sd0Var = new sd0((wie) null);
        this.l = sd0Var;
        sd0 sd0Var2 = new sd0((wie) null);
        this.m = sd0Var2;
        this.q = new l61(i8bVar);
        this.i = z;
        this.j = j;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        j8b j8bVar = i8bVar.w;
        if (i >= 0) {
            qzc b2 = gj7.w1(j8bVar.l1).b2(Long.valueOf(j));
            str = n6f.l(b2);
            sd0Var.p(b2);
            imageReceiver.S(b2, sd0Var, null);
        } else {
            tub O0 = gj7.w1(j8bVar.l1).O0(Long.valueOf(-j));
            if (O0 == null) {
                str = "";
            } else {
                str = O0.title;
            }
            sd0Var.o(O0);
            imageReceiver.S(O0, sd0Var, null);
        }
        imageReceiver.o0(nm.M(56.0f));
        imageReceiver.H();
        imageReceiver.E0 = true;
        sd0Var2.f(21);
        sd0Var2.g(aje.u0(aje.W7, j8bVar.k1));
        this.n = new qfe(str, 12.0f, null);
    }

    public final void a(Canvas canvas) {
        float f;
        float f2;
        float f3;
        boolean z = false;
        float f4 = this.c.f(false, this.a);
        int i = this.a;
        i8b i8bVar = this.w;
        if (i >= 0 && i < i8bVar.d.size()) {
            z = true;
        }
        float e = this.d.e(z);
        canvas.save();
        float width = (i8bVar.getWidth() - nm.M(80.0f)) / Math.max(1.0f, i8bVar.n);
        float M = ((i8bVar.n - (f4 + 0.5f)) * width) + nm.M(40.0f);
        float M2 = nm.M(40.0f);
        float f5 = width / 2.0f;
        this.b.set(M - f5, M2 - nm.M(50.0f), f5 + M, nm.M(50.0f) + M2);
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
                imageReceiver.g0(M - (nm.M(56.0f) / 2.0f), M2 - (nm.M(56.0f) / 2.0f), nm.M(56.0f), nm.M(56.0f));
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
                int M3 = i2 - (nm.M(56.0f) / 2);
                int i3 = (int) M2;
                int M4 = i3 - (nm.M(56.0f) / 2);
                int M5 = (nm.M(56.0f) / 2) + i2;
                int M6 = (nm.M(56.0f) / 2) + i3;
                sd0 sd0Var = this.m;
                sd0Var.setBounds(M3, M4, M5, M6);
                sd0Var.y = (int) (e * f3 * e2);
                sd0Var.draw(canvas);
                sd0Var.y = 255;
            }
        } else {
            f = 40.0f;
            f2 = 2.0f;
            f3 = 255.0f;
        }
        RectF rectF = nm.P;
        rectF.set((M - (this.o.c / f2)) - nm.M(5.66f), (nm.M(23.0f) + M2) - (nm.M(16.0f) / f2), (this.o.c / f2) + M + nm.M(5.66f), (nm.M(16.0f) / f2) + nm.M(23.0f) + M2);
        canvas.drawRoundRect(rectF, rectF.height() / f2, rectF.height() / f2, i8bVar.f);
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
        qfe qfeVar = this.o;
        qfeVar.c(M - (qfeVar.c / f2), nm.M(23.0f) + M2, e, -1, canvas);
        qfe qfeVar2 = this.n;
        qfeVar2.p = width - nm.M(4.0f);
        qfeVar2.c(M - (this.n.j() / f2), nm.M(42.0f) + M2, e, aje.u0(aje.A6, i8bVar.w.k1), canvas);
        if (this.v > 0) {
            int i5 = (int) M;
            int i6 = (int) M2;
            this.t.setBounds(i5 - nm.M(12.0f), i6 - nm.M(f), nm.M(12.0f) + i5, i6 - nm.M(16.0f));
            this.s.setBounds(i5 - nm.M(12.0f), i6 - nm.M(f), nm.M(12.0f) + i5, i6 - nm.M(16.0f));
            this.t.setAlpha(i4);
            this.s.setAlpha(i4);
            this.t.draw(canvas);
            this.s.draw(canvas);
            qfe qfeVar3 = this.u;
            qfeVar3.c(M - (qfeVar3.c / f2), M2 - nm.M(27.0f), e, -1, canvas);
        }
        canvas.restore();
    }

    public final void b(long j) {
        long j2;
        boolean z;
        String str;
        String str2;
        i8b i8bVar = this.w;
        j8b j8bVar = i8bVar.w;
        if (this.i) {
            if (this.p) {
                j2 = 2666000;
            } else if (this.j == b6f.h(j8bVar.l1).e()) {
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
                    j = b6f.h(j8bVar.l1).e();
                }
                this.j = j;
                if (this.p) {
                    str2 = ki6.M0(2131744501, null);
                } else {
                    int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    ImageReceiver imageReceiver = this.k;
                    sd0 sd0Var = this.l;
                    if (i2 >= 0) {
                        qzc b2 = gj7.w1(j8bVar.l1).b2(Long.valueOf(this.j));
                        str = n6f.l(b2);
                        sd0Var.p(b2);
                        imageReceiver.S(b2, sd0Var, null);
                    } else {
                        tub O0 = gj7.w1(j8bVar.l1).O0(Long.valueOf(-this.j));
                        if (O0 == null) {
                            str = "";
                        } else {
                            str = O0.title;
                        }
                        sd0Var.o(O0);
                        imageReceiver.S(O0, sd0Var, null);
                    }
                    str2 = str;
                }
                this.n = new qfe(str2, 12.0f, null);
                i8bVar.invalidate();
            }
        }
    }
}
