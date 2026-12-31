package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import java.io.File;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;
public final class ko9 extends bo9 implements js3 {
    public final TLRPC.Document c0;
    public final RadialProgress2 d0;
    public final ImageReceiver e0;
    public final Paint f0;
    public final TextPaint g0;
    public final TextPaint h0;
    public StaticLayout i0;
    public StaticLayout j0;
    public final int k0;
    public final int l0;
    public final int m0;
    public final int n0;
    public final RectF o0;
    public final boolean p0;
    public byte q0;
    public boolean r0;
    public boolean s0;
    public int t0;
    public final int u0;

    public ko9(fp9 fp9Var, Rect rect, int i, okc okcVar) {
        super(fp9Var, rect, i);
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.e0 = imageReceiver;
        this.f0 = new Paint(1);
        this.g0 = new TextPaint(1);
        this.h0 = new TextPaint(1);
        int M = pm.M(16.0f);
        this.k0 = M;
        int M2 = pm.M(9.0f);
        int M3 = pm.M(42.0f);
        this.m0 = M3;
        this.n0 = pm.M(14.0f);
        this.o0 = new RectF();
        this.t0 = -1;
        TLRPC.Document s = fp9Var.s(okcVar.document_id);
        this.c0 = s;
        int M4 = pm.M(10.0f) + fp9Var.S;
        this.l0 = M4;
        boolean k3 = z77.k3(s);
        this.p0 = k3;
        this.u0 = ls3.q(fp9Var.a).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(null, null);
        this.d0 = radialProgress2;
        radialProgress2.setCircleRadius(M3 / 2);
        if (k3) {
            M = ((pm.M(86.0f) - M3) / 2) + M4;
            M2 = pm.M(10.0f) + ((pm.M(86.0f) - M3) / 2);
        }
        radialProgress2.o(M, M2, M + M3, M3 + M2);
        imageReceiver.o0(pm.M(6.0f));
        imageReceiver.C1 = true;
        if (k3) {
            TLRPC.PhotoSize y = le4.y(s.thumbs, 320, false, null, true);
            imageReceiver.g0(M4, pm.M(10.0f), pm.M(86.0f), pm.M(86.0f));
            imageReceiver.b0(y != null ? tq5.d(y, s) : null, "86_86", sq5.i(s.thumbs), null, fp9Var.b, 1);
        }
        l0();
        m0(false);
    }

    @Override
    public final void G(boolean z) {
        m0(true);
    }

    @Override
    public final int J() {
        float f;
        Rect rect = this.b;
        int i = rect.top;
        if (this.p0) {
            f = 106.0f;
        } else {
            f = 60.0f;
        }
        return pm.M(f) + i + rect.bottom;
    }

    @Override
    public final int K() {
        int i;
        int i2;
        boolean z = this.p0;
        fp9 fp9Var = this.a;
        if (z) {
            i2 = pm.M(86.0f) + (this.l0 - fp9Var.S);
        } else {
            StaticLayout staticLayout = this.j0;
            if (staticLayout != null && staticLayout.getLineCount() > 0) {
                StaticLayout staticLayout2 = this.j0;
                i = (int) Math.ceil(staticLayout2.getLineWidth(staticLayout2.getLineCount() - 1));
            } else {
                i = 0;
            }
            i2 = (this.k0 - fp9Var.S) + this.m0 + this.n0 + i;
        }
        Rect rect = this.b;
        return rect.left + i2 + rect.right;
    }

    @Override
    public final int L() {
        String D;
        String j0;
        int i;
        TLRPC.Document document = this.c0;
        if (document == null) {
            j0 = "";
            D = "";
        } else {
            D = le4.D(document);
            j0 = pm.j0(document.size, false, false);
        }
        int ceil = (int) Math.ceil(Math.max(this.g0.measureText(D), this.h0.measureText(j0)));
        if (this.p0) {
            i = pm.M(107.0f);
        } else {
            i = this.k0 + this.m0 + this.n0;
        }
        int min = Math.min(this.c, Math.max(pm.M(220.0f), pm.M(48.0f) + i + ceil));
        Rect rect = this.b;
        return rect.left + min + rect.right;
    }

    @Override
    public final void S(String str) {
        this.d0.n(true, 1.0f);
        m0(true);
    }

    @Override
    public final void U() {
        View view = this.b0;
        ImageReceiver imageReceiver = this.e0;
        if (view != null) {
            this.d0.l(view);
            imageReceiver.n0(this.b0);
        }
        imageReceiver.H();
        m0(false);
    }

    @Override
    public final void W() {
        this.e0.J();
        ls3.q(this.a.a).v(this);
    }

    @Override
    public final void X(Canvas canvas) {
        Canvas canvas2;
        int i;
        int i2;
        int i3;
        hc2 hc2Var;
        ac2 ac2Var;
        Drawable drawable;
        int i4;
        TLRPC.Document document = this.c0;
        if (document == null) {
            return;
        }
        if (this.t0 != j0()) {
            l0();
        }
        canvas.save();
        fp9 fp9Var = this.a;
        canvas.translate(-fp9Var.S, 0.0f);
        boolean z = this.p0;
        int i5 = this.l0;
        if (z && !this.e0.g(canvas)) {
            if (fp9Var.D()) {
                i4 = ave.tc;
            } else {
                i4 = ave.re;
            }
            int u0 = ave.u0(i4, fp9Var.D);
            Paint paint = this.f0;
            paint.setColor(u0);
            canvas2 = canvas;
            canvas2.drawRoundRect(i5, pm.M(10.0f), pm.M(86.0f) + i5, pm.M(96.0f), pm.M(6.0f), pm.M(6.0f), paint);
        } else {
            canvas2 = canvas;
        }
        this.d0.draw(canvas2);
        if (fp9Var.D()) {
            i = ave.qc;
        } else {
            i = ave.oe;
        }
        this.g0.setColor(ave.u0(i, fp9Var.D));
        if (fp9Var.D()) {
            i2 = ave.dc;
        } else {
            i2 = ave.Yd;
        }
        this.h0.setColor(ave.u0(i2, fp9Var.D));
        if (z) {
            i3 = pm.M(97.0f) + i5;
        } else {
            i3 = this.k0 + this.m0 + this.n0;
        }
        int M = pm.M(11.0f);
        int M2 = pm.M(2.0f);
        canvas2.save();
        float f = i3;
        canvas2.translate(f, M);
        this.i0.draw(canvas2);
        canvas2.restore();
        canvas2.save();
        canvas2.translate(f, M2 + this.i0.getHeight() + M);
        this.j0.draw(canvas2);
        canvas2.restore();
        RectF rectF = this.o0;
        if (document != null && (hc2Var = fp9Var.E) != null && (ac2Var = fp9Var.F) != null && ac2Var.U1(hc2Var)) {
            if (fp9Var.D()) {
                wue wueVar = fp9Var.D;
                if (wueVar != null) {
                    drawable = wueVar.getDrawable("drawableMsgOutMenu");
                } else {
                    drawable = null;
                }
                if (drawable == null) {
                    drawable = ave.R0("drawableMsgOutMenu");
                }
            } else {
                drawable = ave.W3;
            }
            int M3 = (this.t0 + this.b.right) - pm.M(32.0f);
            int M4 = pm.M(7.0f);
            drawable.setBounds(M3, M4, drawable.getIntrinsicWidth() + M3, drawable.getIntrinsicHeight() + M4);
            drawable.draw(canvas2);
            rectF.set(M3 - pm.M(8.0f), 0.0f, pm.M(8.0f) + drawable.getIntrinsicWidth() + M3, pm.M(54.0f));
        } else {
            rectF.setEmpty();
        }
        canvas2.restore();
    }

    @Override
    public final boolean Z(android.view.MotionEvent r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ko9.Z(android.view.MotionEvent):boolean");
    }

    @Override
    public final int getObserverTag() {
        return this.u0;
    }

    @Override
    public final void i(long j, long j2) {
        float min;
        if (j2 <= 0) {
            min = 0.0f;
        } else {
            min = Math.min(1.0f, ((float) j) / ((float) j2));
        }
        this.d0.n(true, min);
        if (this.q0 != 2) {
            m0(true);
        }
    }

    public final int j0() {
        fp9 fp9Var = this.a;
        int i = fp9Var.C;
        int i2 = this.c;
        if (i > 0) {
            Rect rect = this.b;
            i2 = Math.min(i2, Math.max(0, (i - rect.left) - rect.right));
        }
        return i2 + fp9Var.S + fp9Var.T;
    }

    public final File k0() {
        TLRPC.Document document = this.c0;
        if (document == null) {
            return null;
        }
        fp9 fp9Var = this.a;
        le4.I(fp9Var.a);
        File M = le4.M(document, null, false, true);
        if (M != null && M.exists()) {
            return M;
        }
        le4.I(fp9Var.a);
        return le4.M(document, null, true, true);
    }

    public final void l0() {
        int i;
        int i2;
        String D;
        this.t0 = j0();
        if (this.p0) {
            i = pm.M(97.0f);
            i2 = this.l0;
        } else {
            i = this.k0 + this.m0;
            i2 = this.n0;
        }
        int i3 = i + i2;
        int d = c50.d(48.0f, this.t0 - i3, pm.M(40.0f));
        fp9 fp9Var = this.a;
        TextPaint textPaint = this.g0;
        dd8.n(textPaint, pm.M(fp9Var.M - 1));
        this.h0.setTextSize(pm.M(fp9Var.M - 3));
        String str = "";
        TLRPC.Document document = this.c0;
        if (document == null) {
            D = "";
        } else {
            D = le4.D(document);
        }
        CharSequence ellipsize = TextUtils.ellipsize(D, textPaint, d, TextUtils.TruncateAt.END);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        this.i0 = new StaticLayout(ellipsize, this.g0, d, alignment, 1.0f, 0.0f, false);
        if (document != null) {
            str = pm.j0(document.size, false, false);
        }
        this.j0 = new StaticLayout(str, this.h0, d, alignment, 1.0f, 0.0f, false);
    }

    public final void m0(boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        fp9 fp9Var = this.a;
        boolean z2 = this.p0;
        RadialProgress2 radialProgress2 = this.d0;
        if (z2) {
            radialProgress2.f(ave.We, ave.Xe, ave.Ye, ave.Ze);
            radialProgress2.d = ave.u0(ave.Sd, fp9Var.D);
        } else {
            if (fp9Var.D()) {
                i = ave.yc;
            } else {
                i = ave.Te;
            }
            if (fp9Var.D()) {
                i2 = ave.zc;
            } else {
                i2 = ave.Ue;
            }
            if (fp9Var.D()) {
                i3 = ave.Ab;
            } else {
                i3 = ave.fd;
            }
            if (fp9Var.D()) {
                i4 = ave.Bb;
            } else {
                i4 = ave.gd;
            }
            radialProgress2.f(i, i2, i3, i4);
            if (fp9Var.D()) {
                i5 = ave.oc;
            } else {
                i5 = ave.me;
            }
            radialProgress2.d = ave.u0(i5, fp9Var.D);
        }
        String t = le4.t(null, this.c0);
        File k0 = k0();
        int i6 = 4;
        if (k0 != null && k0.exists()) {
            ls3.q(fp9Var.a).v(this);
            this.q0 = (byte) 0;
            if (!z2) {
                i6 = 5;
            }
            radialProgress2.setIcon(i6, false, z);
        } else if (!TextUtils.isEmpty(t)) {
            ls3.q(fp9Var.a).a(t, null, this);
            float f = 0.0f;
            if (le4.I(fp9Var.a).V(t)) {
                this.q0 = (byte) 2;
                Float s = sq5.z().s(t);
                if (s != null) {
                    f = s.floatValue();
                }
                radialProgress2.n(z, f);
                radialProgress2.setIcon(3, true, z);
            } else {
                this.q0 = (byte) 1;
                radialProgress2.n(z, 0.0f);
                radialProgress2.setIcon(2, false, z);
            }
        } else {
            radialProgress2.setIcon(4, false, z);
        }
        View view = this.b0;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override
    public final void m(long j, long j2) {
    }
}
