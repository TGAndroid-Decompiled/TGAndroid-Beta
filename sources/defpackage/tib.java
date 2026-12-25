package defpackage;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class tib {
    public int a;
    public final RectF b = new RectF();
    public final io c;
    public final io d;
    public final io e;
    public LinearGradient f;
    public final Matrix g;
    public final Paint h;
    public final boolean i;
    public long j;
    public final ImageReceiver k;
    public final le0 l;
    public final le0 m;
    public t3c n;
    public t3c o;
    public boolean p;
    public final t71 q;
    public int r;
    public Drawable s;
    public Drawable t;
    public t3c u;
    public int v;
    public final uib w;

    public tib(uib uibVar, boolean z, long j) {
        String str;
        this.w = uibVar;
        k93 k93Var = k93.h;
        this.c = new io(uibVar, 0L, 600L, k93Var);
        this.d = new io(uibVar, 0L, 200L, k93Var);
        this.e = new io(uibVar, 0L, 350L, k93Var);
        this.f = null;
        this.g = new Matrix();
        this.h = new Paint(1);
        ImageReceiver imageReceiver = new ImageReceiver(uibVar);
        this.k = imageReceiver;
        le0 le0Var = new le0((z6c) null);
        this.l = le0Var;
        le0 le0Var2 = new le0((z6c) null);
        this.m = le0Var2;
        this.q = new t71(uibVar);
        this.i = z;
        this.j = j;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        vib vibVar = uibVar.w;
        if (i >= 0) {
            TLRPC.User b2 = cq7.w1(vibVar.l1).b2(Long.valueOf(j));
            str = lvc.l(b2);
            le0Var.q(b2);
            imageReceiver.T(b2, le0Var, null);
        } else {
            TLRPC.Chat O0 = cq7.w1(vibVar.l1).O0(Long.valueOf(-j));
            if (O0 == null) {
                str = "";
            } else {
                str = O0.title;
            }
            le0Var.p(O0);
            imageReceiver.T(O0, le0Var, null);
        }
        imageReceiver.p0(cn.M(56.0f));
        imageReceiver.H();
        imageReceiver.E0 = true;
        le0Var2.f(21);
        le0Var2.g(d7c.u0(d7c.W7, vibVar.k1));
        this.n = new t3c(str, 12.0f, null);
    }

    public final void a(Canvas canvas) {
        float f;
        float f2;
        float f3;
        boolean z = false;
        float f4 = this.c.f(false, this.a);
        int i = this.a;
        uib uibVar = this.w;
        if (i >= 0 && i < uibVar.d.size()) {
            z = true;
        }
        float e = this.d.e(z);
        canvas.save();
        float width = (uibVar.getWidth() - cn.M(80.0f)) / Math.max(1.0f, uibVar.n);
        float M = ((uibVar.n - (f4 + 0.5f)) * width) + cn.M(40.0f);
        float M2 = cn.M(40.0f);
        float f5 = width / 2.0f;
        this.b.set(M - f5, M2 - cn.M(50.0f), f5 + M, cn.M(50.0f) + M2);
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
                imageReceiver.h0(M - (cn.M(56.0f) / 2.0f), M2 - (cn.M(56.0f) / 2.0f), cn.M(56.0f), cn.M(56.0f));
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
                int M3 = i2 - (cn.M(56.0f) / 2);
                int i3 = (int) M2;
                int M4 = i3 - (cn.M(56.0f) / 2);
                int M5 = (cn.M(56.0f) / 2) + i2;
                int M6 = (cn.M(56.0f) / 2) + i3;
                le0 le0Var = this.m;
                le0Var.setBounds(M3, M4, M5, M6);
                le0Var.y = (int) (e * f3 * e2);
                le0Var.draw(canvas);
                le0Var.y = 255;
            }
        } else {
            f = 40.0f;
            f2 = 2.0f;
            f3 = 255.0f;
        }
        RectF rectF = cn.P;
        rectF.set((M - (this.o.c / f2)) - cn.M(5.66f), (cn.M(23.0f) + M2) - (cn.M(16.0f) / f2), (this.o.c / f2) + M + cn.M(5.66f), (cn.M(16.0f) / f2) + cn.M(23.0f) + M2);
        canvas.drawRoundRect(rectF, rectF.height() / f2, rectF.height() / f2, uibVar.f);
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
        t3c t3cVar = this.o;
        t3cVar.c(M - (t3cVar.c / f2), cn.M(23.0f) + M2, e, -1, canvas);
        t3c t3cVar2 = this.n;
        t3cVar2.p = width - cn.M(4.0f);
        t3cVar2.c(M - (this.n.j() / f2), cn.M(42.0f) + M2, e, d7c.u0(d7c.A6, uibVar.w.k1), canvas);
        if (this.v > 0) {
            int i5 = (int) M;
            int i6 = (int) M2;
            this.t.setBounds(i5 - cn.M(12.0f), i6 - cn.M(f), cn.M(12.0f) + i5, i6 - cn.M(16.0f));
            this.s.setBounds(i5 - cn.M(12.0f), i6 - cn.M(f), cn.M(12.0f) + i5, i6 - cn.M(16.0f));
            this.t.setAlpha(i4);
            this.s.setAlpha(i4);
            this.t.draw(canvas);
            this.s.draw(canvas);
            t3c t3cVar3 = this.u;
            t3cVar3.c(M - (t3cVar3.c / f2), M2 - cn.M(27.0f), e, -1, canvas);
        }
        canvas.restore();
    }

    public final void b(long j) {
        long j2;
        boolean z;
        String str;
        String str2;
        uib uibVar = this.w;
        vib vibVar = uibVar.w;
        if (this.i) {
            if (this.p) {
                j2 = 2666000;
            } else if (this.j == yuc.h(vibVar.l1).e()) {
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
                    j = yuc.h(vibVar.l1).e();
                }
                this.j = j;
                if (this.p) {
                    str2 = uo6.M0(2131744501, null);
                } else {
                    int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    ImageReceiver imageReceiver = this.k;
                    le0 le0Var = this.l;
                    if (i2 >= 0) {
                        TLRPC.User b2 = cq7.w1(vibVar.l1).b2(Long.valueOf(this.j));
                        str = lvc.l(b2);
                        le0Var.q(b2);
                        imageReceiver.T(b2, le0Var, null);
                    } else {
                        TLRPC.Chat O0 = cq7.w1(vibVar.l1).O0(Long.valueOf(-this.j));
                        if (O0 == null) {
                            str = "";
                        } else {
                            str = O0.title;
                        }
                        le0Var.p(O0);
                        imageReceiver.T(O0, le0Var, null);
                    }
                    str2 = str;
                }
                this.n = new t3c(str2, 12.0f, null);
                uibVar.invalidate();
            }
        }
    }
}
