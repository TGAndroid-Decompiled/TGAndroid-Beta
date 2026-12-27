package defpackage;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class ljb {
    public int a;
    public final RectF b = new RectF();
    public final go c;
    public final go d;
    public final go e;
    public LinearGradient f;
    public final Matrix g;
    public final Paint h;
    public final boolean i;
    public long j;
    public final ImageReceiver k;
    public final je0 l;
    public final je0 m;
    public eod n;
    public eod o;
    public boolean p;
    public final p71 q;
    public int r;
    public Drawable s;
    public Drawable t;
    public eod u;
    public int v;
    public final mjb w;

    public ljb(mjb mjbVar, boolean z, long j) {
        String str;
        this.w = mjbVar;
        d93 d93Var = d93.h;
        this.c = new go(mjbVar, 0L, 600L, d93Var);
        this.d = new go(mjbVar, 0L, 200L, d93Var);
        this.e = new go(mjbVar, 0L, 350L, d93Var);
        this.f = null;
        this.g = new Matrix();
        this.h = new Paint(1);
        ImageReceiver imageReceiver = new ImageReceiver(mjbVar);
        this.k = imageReceiver;
        je0 je0Var = new je0((krd) null);
        this.l = je0Var;
        je0 je0Var2 = new je0((krd) null);
        this.m = je0Var2;
        this.q = new p71(mjbVar);
        this.i = z;
        this.j = j;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        njb njbVar = mjbVar.w;
        if (i >= 0) {
            TLRPC.User b2 = kq7.w1(njbVar.l1).b2(Long.valueOf(j));
            str = zfe.l(b2);
            je0Var.q(b2);
            imageReceiver.T(b2, je0Var, null);
        } else {
            TLRPC.Chat O0 = kq7.w1(njbVar.l1).O0(Long.valueOf(-j));
            if (O0 == null) {
                str = "";
            } else {
                str = O0.title;
            }
            je0Var.p(O0);
            imageReceiver.T(O0, je0Var, null);
        }
        imageReceiver.p0(an.M(56.0f));
        imageReceiver.H();
        imageReceiver.E0 = true;
        je0Var2.f(21);
        je0Var2.g(ord.u0(ord.W7, njbVar.k1));
        this.n = new eod(str, 12.0f, null);
    }

    public final void a(Canvas canvas) {
        float f;
        float f2;
        float f3;
        boolean z = false;
        float f4 = this.c.f(false, this.a);
        int i = this.a;
        mjb mjbVar = this.w;
        if (i >= 0 && i < mjbVar.d.size()) {
            z = true;
        }
        float e = this.d.e(z);
        canvas.save();
        float width = (mjbVar.getWidth() - an.M(80.0f)) / Math.max(1.0f, mjbVar.n);
        float M = ((mjbVar.n - (f4 + 0.5f)) * width) + an.M(40.0f);
        float M2 = an.M(40.0f);
        float f5 = width / 2.0f;
        this.b.set(M - f5, M2 - an.M(50.0f), f5 + M, an.M(50.0f) + M2);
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
                imageReceiver.h0(M - (an.M(56.0f) / 2.0f), M2 - (an.M(56.0f) / 2.0f), an.M(56.0f), an.M(56.0f));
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
                int M3 = i2 - (an.M(56.0f) / 2);
                int i3 = (int) M2;
                int M4 = i3 - (an.M(56.0f) / 2);
                int M5 = (an.M(56.0f) / 2) + i2;
                int M6 = (an.M(56.0f) / 2) + i3;
                je0 je0Var = this.m;
                je0Var.setBounds(M3, M4, M5, M6);
                je0Var.y = (int) (e * f3 * e2);
                je0Var.draw(canvas);
                je0Var.y = 255;
            }
        } else {
            f = 40.0f;
            f2 = 2.0f;
            f3 = 255.0f;
        }
        RectF rectF = an.P;
        rectF.set((M - (this.o.c / f2)) - an.M(5.66f), (an.M(23.0f) + M2) - (an.M(16.0f) / f2), (this.o.c / f2) + M + an.M(5.66f), (an.M(16.0f) / f2) + an.M(23.0f) + M2);
        canvas.drawRoundRect(rectF, rectF.height() / f2, rectF.height() / f2, mjbVar.f);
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
        eod eodVar = this.o;
        eodVar.c(M - (eodVar.c / f2), an.M(23.0f) + M2, e, -1, canvas);
        eod eodVar2 = this.n;
        eodVar2.p = width - an.M(4.0f);
        eodVar2.c(M - (this.n.j() / f2), an.M(42.0f) + M2, e, ord.u0(ord.A6, mjbVar.w.k1), canvas);
        if (this.v > 0) {
            int i5 = (int) M;
            int i6 = (int) M2;
            this.t.setBounds(i5 - an.M(12.0f), i6 - an.M(f), an.M(12.0f) + i5, i6 - an.M(16.0f));
            this.s.setBounds(i5 - an.M(12.0f), i6 - an.M(f), an.M(12.0f) + i5, i6 - an.M(16.0f));
            this.t.setAlpha(i4);
            this.s.setAlpha(i4);
            this.t.draw(canvas);
            this.s.draw(canvas);
            eod eodVar3 = this.u;
            eodVar3.c(M - (eodVar3.c / f2), M2 - an.M(27.0f), e, -1, canvas);
        }
        canvas.restore();
    }

    public final void b(long j) {
        long j2;
        boolean z;
        String str;
        String str2;
        mjb mjbVar = this.w;
        njb njbVar = mjbVar.w;
        if (this.i) {
            if (this.p) {
                j2 = 2666000;
            } else if (this.j == mfe.h(njbVar.l1).e()) {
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
                    j = mfe.h(njbVar.l1).e();
                }
                this.j = j;
                if (this.p) {
                    str2 = qo6.M0(2131744501, null);
                } else {
                    int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    ImageReceiver imageReceiver = this.k;
                    je0 je0Var = this.l;
                    if (i2 >= 0) {
                        TLRPC.User b2 = kq7.w1(njbVar.l1).b2(Long.valueOf(this.j));
                        str = zfe.l(b2);
                        je0Var.q(b2);
                        imageReceiver.T(b2, je0Var, null);
                    } else {
                        TLRPC.Chat O0 = kq7.w1(njbVar.l1).O0(Long.valueOf(-this.j));
                        if (O0 == null) {
                            str = "";
                        } else {
                            str = O0.title;
                        }
                        je0Var.p(O0);
                        imageReceiver.T(O0, je0Var, null);
                    }
                    str2 = str;
                }
                this.n = new eod(str2, 12.0f, null);
                mjbVar.invalidate();
            }
        }
    }
}
