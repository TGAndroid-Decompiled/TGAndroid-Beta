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
public final class rn9 extends sn9 implements wq3, hq7 {
    public final a77 Z;
    public final TLRPC.Document a0;
    public final RadialProgress2 b0;
    public final j2a c0;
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

    public rn9(wo9 wo9Var, Rect rect, int i, TL_iv.pageBlockAudio pageblockaudio) {
        super(wo9Var, rect, i);
        TLRPC.Document document;
        this.d0 = new TextPaint(1);
        int M = hl.M(16.0f);
        this.h0 = M;
        int M2 = hl.M(9.0f);
        this.i0 = M2;
        int M3 = hl.M(44.0f);
        this.j0 = M3;
        this.n0 = -1;
        this.p0 = new RectF();
        a77 a77Var = (a77) wo9Var.m.get(pageblockaudio);
        this.Z = a77Var;
        if (a77Var != null) {
            document = a77Var.F0();
        } else {
            document = null;
        }
        this.a0 = document;
        this.t0 = yq3.q(wo9Var.a).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(null, null);
        this.b0 = radialProgress2;
        radialProgress2.setCircleRadius(hl.M(24.0f));
        radialProgress2.p(M, M2, M + M3, M3 + M2);
        j2a j2aVar = new j2a(null);
        this.c0 = j2aVar;
        j2aVar.h = new pi9(this, (byte) 6);
        l0();
        m0(false);
    }

    @Override
    public final void A(boolean z) {
        m0(true);
    }

    @Override
    public final int K() {
        return L();
    }

    @Override
    public final void M(String str) {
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
        wo9 wo9Var = this.a;
        int i = wo9Var.a;
        int i2 = wo9Var.a;
        lq7.f(i).b(this, lq7.h2);
        lq7.f(i2).b(this, lq7.f2);
        lq7.f(i2).b(this, lq7.g2);
        lq7.f(i2).b(this, lq7.e2);
    }

    @Override
    public final void W() {
        wo9 wo9Var = this.a;
        yq3.q(wo9Var.a).v(this);
        int i = wo9Var.a;
        lq7.f(i).n(this, lq7.h2);
        lq7.f(i).n(this, lq7.f2);
        lq7.f(i).n(this, lq7.g2);
        lq7.f(i).n(this, lq7.e2);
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
            wo9 wo9Var = this.a;
            if (i11 != i12 + wo9Var.S + wo9Var.T || this.o0 != j0()) {
                l0();
            }
            canvas.save();
            canvas.translate(-wo9Var.S, 0.0f);
            if (wo9Var.D()) {
                i = xrb.Ec;
            } else {
                i = xrb.Ze;
            }
            if (wo9Var.D()) {
                i2 = xrb.Fc;
            } else {
                i2 = xrb.af;
            }
            if (wo9Var.D()) {
                i3 = xrb.Gb;
            } else {
                i3 = xrb.ld;
            }
            if (wo9Var.D()) {
                i4 = xrb.Hb;
            } else {
                i4 = xrb.md;
            }
            RadialProgress2 radialProgress2 = this.b0;
            radialProgress2.g(i, i2, i3, i4);
            if (wo9Var.D()) {
                i5 = xrb.uc;
            } else {
                i5 = xrb.se;
            }
            radialProgress2.d = xrb.v0(i5, wo9Var.D);
            radialProgress2.draw(canvas);
            if (wo9Var.D()) {
                i6 = xrb.nc;
            } else {
                i6 = xrb.le;
            }
            int v0 = xrb.v0(i6, wo9Var.D);
            if (wo9Var.D()) {
                i7 = xrb.oc;
            } else {
                i7 = xrb.me;
            }
            int v02 = xrb.v0(i7, wo9Var.D);
            if (wo9Var.D()) {
                i8 = xrb.qc;
            } else {
                i8 = xrb.oe;
            }
            int v03 = xrb.v0(i8, wo9Var.D);
            if (wo9Var.D()) {
                i9 = xrb.qc;
            } else {
                i9 = xrb.oe;
            }
            int v04 = xrb.v0(i9, wo9Var.D);
            if (wo9Var.D()) {
                i10 = xrb.pc;
            } else {
                i10 = xrb.ne;
            }
            int v05 = xrb.v0(i10, wo9Var.D);
            j2a j2aVar = this.c0;
            j2aVar.f(v0, v02, v03, v04, v05);
            canvas.save();
            canvas.translate(this.k0, this.l0);
            j2aVar.b(canvas);
            canvas.restore();
            StaticLayout staticLayout = this.f0;
            int i13 = this.h0;
            if (staticLayout != null) {
                canvas.save();
                canvas.translate(hl.M(54.0f) + i13, hl.M(6.0f) + this.l0);
                this.f0.draw(canvas);
                canvas.restore();
            }
            if (this.e0 != null) {
                canvas.save();
                canvas.translate(hl.M(54.0f) + i13, this.l0 - hl.M(16.0f));
                this.e0.draw(canvas);
                canvas.restore();
            }
            boolean z = this.o0;
            RectF rectF = this.p0;
            if (z) {
                if (wo9Var.D()) {
                    trb trbVar = wo9Var.D;
                    if (trbVar != null) {
                        drawable = trbVar.getDrawable("drawableMsgOutMenu");
                    } else {
                        drawable = null;
                    }
                    if (drawable == null) {
                        drawable = xrb.P0("drawableMsgOutMenu");
                    }
                } else {
                    drawable = xrb.c4;
                }
                int M = (this.n0 + this.b.right) - hl.M(32.0f);
                int M2 = hl.M(7.0f);
                drawable.setBounds(M, M2, drawable.getIntrinsicWidth() + M, drawable.getIntrinsicHeight() + M2);
                drawable.draw(canvas);
                rectF.set(M - hl.M(8.0f), 0.0f, hl.M(8.0f) + drawable.getIntrinsicWidth() + M, hl.M(54.0f));
            } else {
                rectF.setEmpty();
            }
            canvas.restore();
        }
    }

    @Override
    public final boolean Z(android.view.MotionEvent r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rn9.Z(android.view.MotionEvent):boolean");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        a77 a77Var;
        a77 a77Var2 = this.Z;
        if (a77Var2 != null) {
            if (i == lq7.h2) {
                m0(true);
            } else if (i != lq7.f2 && i != lq7.g2) {
                if (i == lq7.e2 && a77Var2.e1() == ((Integer) objArr[0]).intValue() && (a77Var = MediaController.z().v0) != null) {
                    a77Var2.b0 = a77Var.b0;
                    a77Var2.i0 = a77Var.i0;
                    a77Var2.j0 = a77Var.j0;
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
        wo9 wo9Var;
        fc2 fc2Var;
        zb2 zb2Var;
        if (this.a0 != null && (fc2Var = (wo9Var = this.a).E) != null && (zb2Var = wo9Var.F) != null && zb2Var.W1(fc2Var)) {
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
        wo9 wo9Var = this.a;
        this.n0 = this.c + wo9Var.S + wo9Var.T;
        this.o0 = j0();
        int M = hl.M(50.0f) + this.h0;
        int i = this.j0;
        int i2 = M + i;
        this.k0 = i2;
        int i3 = this.n0 - i2;
        if (this.o0) {
            f = 42.0f;
        } else {
            f = 18.0f;
        }
        this.m0 = b00.d(f, i3, 0);
        a77 a77Var = this.Z;
        if (a77Var != null) {
            str = a77Var.w1(false);
        } else {
            str = null;
        }
        if (a77Var != null) {
            str2 = a77Var.y1(false);
        } else {
            str2 = null;
        }
        boolean isEmpty = TextUtils.isEmpty(str2);
        int i4 = this.i0;
        if (isEmpty && TextUtils.isEmpty(str)) {
            this.e0 = null;
            this.l0 = ((i - hl.M(30.0f)) / 2) + i4;
        } else {
            if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
                spannableStringBuilder = new SpannableStringBuilder(se4.q(str, " - ", str2));
            } else if (!TextUtils.isEmpty(str2)) {
                spannableStringBuilder = new SpannableStringBuilder(str2);
            } else {
                spannableStringBuilder = new SpannableStringBuilder(str);
            }
            if (!TextUtils.isEmpty(str)) {
                spannableStringBuilder.setSpan(new xbc(hl.o()), 0, str.length(), 18);
            }
            this.d0.setTextSize(hl.M(16.0f));
            int M2 = hl.M(50.0f) + this.m0;
            this.e0 = new StaticLayout(TextUtils.ellipsize(spannableStringBuilder, xrb.O2, M2, TextUtils.TruncateAt.END), this.d0, M2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.l0 = hl.M(11.0f) + ((i - hl.M(30.0f)) / 2) + i4;
        }
        this.c0.h(this.m0, hl.M(30.0f));
    }

    public final void m0(boolean z) {
        File K;
        boolean z2;
        int i = this.a.a;
        TLRPC.Document document = this.a0;
        String s = zc4.s(null, document);
        byte b = 1;
        if (document == null) {
            K = null;
        } else {
            zc4.H(i);
            K = zc4.K(document, null, true, true);
        }
        if (K != null && K.exists()) {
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
        a77 a77Var = this.Z;
        if (z2) {
            yq3.q(i).v(this);
            if (MediaController.z().H(a77Var) && !MediaController.z().G()) {
                this.q0 = (byte) 1;
            } else {
                this.q0 = (byte) 0;
            }
            radialProgress2.setIcon(k0(), false, z);
        } else {
            yq3.q(i).a(s, null, this);
            if (qia.x0 && a77Var != null && a77Var.I3() && !a77.Q5(a77Var.k) && !ig3.B(a77.B0(a77Var.k))) {
                if (!MediaController.z().H(a77Var) || MediaController.z().G()) {
                    b = 0;
                }
                this.q0 = b;
                radialProgress2.setIcon(k0(), false, z);
            } else {
                float f = 0.0f;
                if (!zc4.H(i).T(s)) {
                    this.q0 = (byte) 2;
                    radialProgress2.o(z, 0.0f);
                    radialProgress2.setIcon(k0(), false, z);
                } else {
                    this.q0 = (byte) 3;
                    Float s2 = lp5.z().s(s);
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
        a77 a77Var;
        int i;
        int i2;
        TLRPC.Document document = this.a0;
        if (document != null && (a77Var = this.Z) != null) {
            j2a j2aVar = this.c0;
            if (!j2aVar.e) {
                j2aVar.g(a77Var.b0);
            }
            if (MediaController.z().H(a77Var)) {
                i = a77Var.i0;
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
            String h0 = hl.h0(i, false, false);
            String str = this.g0;
            TextPaint textPaint = this.d0;
            if (str == null || !str.equals(h0)) {
                this.g0 = h0;
                textPaint.setTextSize(hl.M(16.0f));
                this.f0 = new StaticLayout(h0, textPaint, (int) Math.ceil(textPaint.measureText(h0)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            }
            wo9 wo9Var = this.a;
            if (wo9Var.D()) {
                i2 = xrb.Wc;
            } else {
                i2 = xrb.Vc;
            }
            textPaint.setColor(xrb.v0(i2, wo9Var.D));
            View view = this.Y;
            if (view != null) {
                view.invalidate();
            }
        }
    }

    @Override
    public final void l(long j, long j2) {
    }
}
