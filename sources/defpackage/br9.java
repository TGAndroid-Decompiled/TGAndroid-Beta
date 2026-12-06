package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.RadialProgress2;
public final class br9 extends cr9 implements qs3, ut7 {
    public final k97 Z;
    public final TLRPC.Document a0;
    public final RadialProgress2 b0;
    public final u5a c0;
    public final TextPaint d0;
    public StaticLayout e0;
    public StaticLayout f0;
    public String g0;
    public final int h0;
    public final int i0;
    public final int j0;
    public int k0;
    public int l0;
    public int m0;
    public int n0;
    public boolean o0;
    public final RectF p0;
    public byte q0;
    public boolean r0;
    public boolean s0;
    public final int t0;

    public br9(gs9 gs9Var, Rect rect, int i, TL_iv.pageBlockAudio pageblockaudio) {
        super(gs9Var, rect, i);
        TLRPC.Document document;
        this.d0 = new TextPaint(1);
        int M = ul.M(16.0f);
        this.h0 = M;
        int M2 = ul.M(9.0f);
        this.i0 = M2;
        int M3 = ul.M(44.0f);
        this.j0 = M3;
        this.n0 = -1;
        this.p0 = new RectF();
        k97 k97Var = (k97) gs9Var.m.get(pageblockaudio);
        this.Z = k97Var;
        if (k97Var != null) {
            document = k97Var.F0();
        } else {
            document = null;
        }
        this.a0 = document;
        this.t0 = ss3.q(gs9Var.a).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(null, null);
        this.b0 = radialProgress2;
        radialProgress2.setCircleRadius(ul.M(24.0f));
        radialProgress2.p(M, M2, M + M3, M3 + M2);
        u5a u5aVar = new u5a(null);
        this.c0 = u5aVar;
        u5aVar.h = new am9(this, (byte) 6);
        l0();
        m0(false);
    }

    @Override
    public final void C(boolean z) {
        m0(true);
    }

    @Override
    public final int K() {
        return L();
    }

    @Override
    public final void O(String str) {
        this.b0.o(true, 1.0f);
        m0(true);
    }

    @Override
    public final boolean R() {
        return this.c0.e;
    }

    @Override
    public final void U() {
        View view = this.Y;
        if (view != null) {
            this.b0.m(view);
            this.c0.s = this.Y;
        }
        m0(false);
        gs9 gs9Var = this.a;
        int i = gs9Var.a;
        int i2 = gs9Var.a;
        yt7.f(i).b(this, yt7.j2);
        yt7.f(i2).b(this, yt7.h2);
        yt7.f(i2).b(this, yt7.i2);
        yt7.f(i2).b(this, yt7.g2);
    }

    @Override
    public final void W() {
        gs9 gs9Var = this.a;
        ss3.q(gs9Var.a).v(this);
        int i = gs9Var.a;
        yt7.f(i).n(this, yt7.j2);
        yt7.f(i).n(this, yt7.h2);
        yt7.f(i).n(this, yt7.i2);
        yt7.f(i).n(this, yt7.g2);
    }

    @Override
    public final void X(Canvas canvas) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        Drawable drawable;
        if (this.Z != null && this.a0 != null) {
            int i11 = this.n0;
            int i12 = this.c;
            gs9 gs9Var = this.a;
            if (i11 != i12 + gs9Var.S + gs9Var.T || this.o0 != j0()) {
                l0();
            }
            canvas.save();
            canvas.translate(-gs9Var.S, 0.0f);
            if (gs9Var.D()) {
                i = svb.Ec;
            } else {
                i = svb.Ze;
            }
            if (gs9Var.D()) {
                i2 = svb.Fc;
            } else {
                i2 = svb.af;
            }
            if (gs9Var.D()) {
                i3 = svb.Gb;
            } else {
                i3 = svb.ld;
            }
            if (gs9Var.D()) {
                i4 = svb.Hb;
            } else {
                i4 = svb.md;
            }
            RadialProgress2 radialProgress2 = this.b0;
            radialProgress2.g(i, i2, i3, i4);
            if (gs9Var.D()) {
                i5 = svb.uc;
            } else {
                i5 = svb.se;
            }
            radialProgress2.d = svb.w0(i5, gs9Var.D);
            radialProgress2.draw(canvas);
            if (gs9Var.D()) {
                i6 = svb.nc;
            } else {
                i6 = svb.le;
            }
            int w0 = svb.w0(i6, gs9Var.D);
            if (gs9Var.D()) {
                i7 = svb.oc;
            } else {
                i7 = svb.me;
            }
            int w02 = svb.w0(i7, gs9Var.D);
            if (gs9Var.D()) {
                i8 = svb.qc;
            } else {
                i8 = svb.oe;
            }
            int w03 = svb.w0(i8, gs9Var.D);
            if (gs9Var.D()) {
                i9 = svb.qc;
            } else {
                i9 = svb.oe;
            }
            int w04 = svb.w0(i9, gs9Var.D);
            if (gs9Var.D()) {
                i10 = svb.pc;
            } else {
                i10 = svb.ne;
            }
            int w05 = svb.w0(i10, gs9Var.D);
            u5a u5aVar = this.c0;
            u5aVar.f(w0, w02, w03, w04, w05);
            canvas.save();
            canvas.translate(this.k0, this.l0);
            u5aVar.b(canvas);
            canvas.restore();
            StaticLayout staticLayout = this.f0;
            int i13 = this.h0;
            if (staticLayout != null) {
                canvas.save();
                canvas.translate(ul.M(54.0f) + i13, ul.M(6.0f) + this.l0);
                this.f0.draw(canvas);
                canvas.restore();
            }
            if (this.e0 != null) {
                canvas.save();
                canvas.translate(ul.M(54.0f) + i13, this.l0 - ul.M(16.0f));
                this.e0.draw(canvas);
                canvas.restore();
            }
            boolean z = this.o0;
            RectF rectF = this.p0;
            if (z) {
                if (gs9Var.D()) {
                    nvb nvbVar = gs9Var.D;
                    if (nvbVar != null) {
                        drawable = nvbVar.getDrawable("drawableMsgOutMenu");
                    } else {
                        drawable = null;
                    }
                    if (drawable == null) {
                        drawable = svb.Q0("drawableMsgOutMenu");
                    }
                } else {
                    drawable = svb.c4;
                }
                int M = (this.n0 + this.b.right) - ul.M(32.0f);
                int M2 = ul.M(7.0f);
                drawable.setBounds(M, M2, drawable.getIntrinsicWidth() + M, drawable.getIntrinsicHeight() + M2);
                drawable.draw(canvas);
                rectF.set(M - ul.M(8.0f), 0.0f, ul.M(8.0f) + drawable.getIntrinsicWidth() + M, ul.M(54.0f));
            } else {
                rectF.setEmpty();
            }
            canvas.restore();
        }
    }

    @Override
    public final boolean Z(android.view.MotionEvent r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.br9.Z(android.view.MotionEvent):boolean");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        k97 k97Var;
        k97 k97Var2 = this.Z;
        if (k97Var2 != null) {
            if (i == yt7.j2) {
                m0(true);
            } else if (i != yt7.h2 && i != yt7.i2) {
                if (i == yt7.g2 && k97Var2.f1() == ((Integer) objArr[0]).intValue() && (k97Var = MediaController.z().v0) != null) {
                    k97Var2.b0 = k97Var.b0;
                    k97Var2.i0 = k97Var.i0;
                    k97Var2.j0 = k97Var.j0;
                    n0();
                }
            } else {
                m0(true);
            }
        }
    }

    @Override
    public final int getObserverTag() {
        return this.t0;
    }

    @Override
    public final void h(long j, long j2) {
        float f;
        if (j2 <= 0) {
            f = 0.0f;
        } else {
            f = ((float) j) / ((float) j2);
        }
        this.b0.o(true, Math.min(1.0f, f));
        if (this.q0 != 3) {
            m0(true);
        }
    }

    public final boolean j0() {
        gs9 gs9Var;
        qd2 qd2Var;
        kd2 kd2Var;
        if (this.a0 != null && (qd2Var = (gs9Var = this.a).E) != null && (kd2Var = gs9Var.F) != null && kd2Var.V1(qd2Var)) {
            return true;
        }
        return false;
    }

    public final int k0() {
        byte b = this.q0;
        if (b == 1) {
            return 1;
        }
        if (b == 2) {
            return 2;
        }
        if (b == 3) {
            return 3;
        }
        return 0;
    }

    public final void l0() {
        float f;
        String str;
        String str2;
        SpannableStringBuilder spannableStringBuilder;
        gs9 gs9Var = this.a;
        this.n0 = this.c + gs9Var.S + gs9Var.T;
        this.o0 = j0();
        int M = ul.M(50.0f) + this.h0;
        int i = this.j0;
        int i2 = M + i;
        this.k0 = i2;
        int i3 = this.n0 - i2;
        if (this.o0) {
            f = 42.0f;
        } else {
            f = 18.0f;
        }
        this.m0 = f10.d(f, i3, 0);
        k97 k97Var = this.Z;
        if (k97Var != null) {
            str = k97Var.x1(false);
        } else {
            str = null;
        }
        if (k97Var != null) {
            str2 = k97Var.z1(false);
        } else {
            str2 = null;
        }
        boolean isEmpty = TextUtils.isEmpty(str2);
        int i4 = this.i0;
        if (isEmpty && TextUtils.isEmpty(str)) {
            this.e0 = null;
            this.l0 = ((i - ul.M(30.0f)) / 2) + i4;
        } else {
            if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
                spannableStringBuilder = new SpannableStringBuilder(xg4.p(str, " - ", str2));
            } else if (!TextUtils.isEmpty(str2)) {
                spannableStringBuilder = new SpannableStringBuilder(str2);
            } else {
                spannableStringBuilder = new SpannableStringBuilder(str);
            }
            if (!TextUtils.isEmpty(str)) {
                spannableStringBuilder.setSpan(new vfc(ul.o()), 0, str.length(), 18);
            }
            this.d0.setTextSize(ul.M(16.0f));
            int M2 = ul.M(50.0f) + this.m0;
            this.e0 = new StaticLayout(TextUtils.ellipsize(spannableStringBuilder, svb.O2, M2, TextUtils.TruncateAt.END), this.d0, M2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.l0 = ul.M(11.0f) + ((i - ul.M(30.0f)) / 2) + i4;
        }
        this.c0.h(this.m0, ul.M(30.0f));
    }

    public final void m0(boolean z) {
        File L;
        boolean z2;
        int i = this.a.a;
        TLRPC.Document document = this.a0;
        String s = df4.s(null, document);
        byte b = 1;
        if (document == null) {
            L = null;
        } else {
            df4.H(i);
            L = df4.L(document, null, true, true);
        }
        if (L != null && L.exists()) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean isEmpty = TextUtils.isEmpty(s);
        RadialProgress2 radialProgress2 = this.b0;
        if (isEmpty) {
            radialProgress2.setIcon(4, false, false);
            return;
        }
        k97 k97Var = this.Z;
        if (z2) {
            ss3.q(i).v(this);
            if (MediaController.z().H(k97Var) && !MediaController.z().G()) {
                this.q0 = (byte) 1;
            } else {
                this.q0 = (byte) 0;
            }
            radialProgress2.setIcon(k0(), false, z);
        } else {
            ss3.q(i).a(s, null, this);
            if (fma.w0 && k97Var != null && k97Var.J3() && !k97.S5(k97Var.k) && !ai3.B(k97.B0(k97Var.k))) {
                if (!MediaController.z().H(k97Var) || MediaController.z().G()) {
                    b = 0;
                }
                this.q0 = b;
                radialProgress2.setIcon(k0(), false, z);
            } else {
                float f = 0.0f;
                if (!df4.H(i).U(s)) {
                    this.q0 = (byte) 2;
                    radialProgress2.o(z, 0.0f);
                    radialProgress2.setIcon(k0(), false, z);
                } else {
                    this.q0 = (byte) 3;
                    Float s2 = rr5.z().s(s);
                    if (s2 != null) {
                        f = s2.floatValue();
                    }
                    radialProgress2.o(z, f);
                    radialProgress2.setIcon(k0(), true, z);
                }
            }
        }
        n0();
    }

    public final void n0() {
        k97 k97Var;
        int i;
        int i2;
        TLRPC.Document document = this.a0;
        if (document != null && (k97Var = this.Z) != null) {
            u5a u5aVar = this.c0;
            if (!u5aVar.e) {
                u5aVar.g(k97Var.b0);
            }
            if (MediaController.z().H(k97Var)) {
                i = k97Var.i0;
            } else {
                int i3 = 0;
                while (true) {
                    if (i3 < document.attributes.size()) {
                        TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i3);
                        if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                            i = (int) documentAttribute.duration;
                            break;
                        }
                        i3++;
                    } else {
                        i = 0;
                        break;
                    }
                }
            }
            String h0 = ul.h0(i, false, false);
            String str = this.g0;
            TextPaint textPaint = this.d0;
            if (str == null || !str.equals(h0)) {
                this.g0 = h0;
                textPaint.setTextSize(ul.M(16.0f));
                this.f0 = new StaticLayout(h0, textPaint, (int) Math.ceil(textPaint.measureText(h0)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            }
            gs9 gs9Var = this.a;
            if (gs9Var.D()) {
                i2 = svb.Wc;
            } else {
                i2 = svb.Vc;
            }
            textPaint.setColor(svb.w0(i2, gs9Var.D));
            View view = this.Y;
            if (view != null) {
                view.invalidate();
            }
        }
    }

    @Override
    public final void m(long j, long j2) {
    }
}
