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
public final class mp9 extends np9 implements ks3, as7 {
    public final t87 Z;
    public final TLRPC.Document a0;
    public final RadialProgress2 b0;
    public final c4a c0;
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

    public mp9(rq9 rq9Var, Rect rect, int i, TL_iv.pageBlockAudio pageblockaudio) {
        super(rq9Var, rect, i);
        TLRPC.Document document;
        this.d0 = new TextPaint(1);
        int M = ol.M(16.0f);
        this.h0 = M;
        int M2 = ol.M(9.0f);
        this.i0 = M2;
        int M3 = ol.M(44.0f);
        this.j0 = M3;
        this.n0 = -1;
        this.p0 = new RectF();
        t87 t87Var = (t87) rq9Var.m.get(pageblockaudio);
        this.Z = t87Var;
        if (t87Var != null) {
            document = t87Var.F0();
        } else {
            document = null;
        }
        this.a0 = document;
        this.t0 = ms3.q(rq9Var.a).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(null, null);
        this.b0 = radialProgress2;
        radialProgress2.setCircleRadius(ol.M(24.0f));
        radialProgress2.p(M, M2, M + M3, M3 + M2);
        c4a c4aVar = new c4a(null);
        this.c0 = c4aVar;
        c4aVar.h = new jk9(this, (byte) 6);
        l0();
        m0(false);
    }

    @Override
    public final void B(boolean z) {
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
        rq9 rq9Var = this.a;
        int i = rq9Var.a;
        int i2 = rq9Var.a;
        es7.f(i).b(this, es7.h2);
        es7.f(i2).b(this, es7.f2);
        es7.f(i2).b(this, es7.g2);
        es7.f(i2).b(this, es7.e2);
    }

    @Override
    public final void W() {
        rq9 rq9Var = this.a;
        ms3.q(rq9Var.a).v(this);
        int i = rq9Var.a;
        es7.f(i).n(this, es7.h2);
        es7.f(i).n(this, es7.f2);
        es7.f(i).n(this, es7.g2);
        es7.f(i).n(this, es7.e2);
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
            rq9 rq9Var = this.a;
            if (i11 != i12 + rq9Var.S + rq9Var.T || this.o0 != j0()) {
                l0();
            }
            canvas.save();
            canvas.translate(-rq9Var.S, 0.0f);
            if (rq9Var.D()) {
                i = xtb.Ec;
            } else {
                i = xtb.Ze;
            }
            if (rq9Var.D()) {
                i2 = xtb.Fc;
            } else {
                i2 = xtb.af;
            }
            if (rq9Var.D()) {
                i3 = xtb.Gb;
            } else {
                i3 = xtb.ld;
            }
            if (rq9Var.D()) {
                i4 = xtb.Hb;
            } else {
                i4 = xtb.md;
            }
            RadialProgress2 radialProgress2 = this.b0;
            radialProgress2.g(i, i2, i3, i4);
            if (rq9Var.D()) {
                i5 = xtb.uc;
            } else {
                i5 = xtb.se;
            }
            radialProgress2.d = xtb.v0(i5, rq9Var.D);
            radialProgress2.draw(canvas);
            if (rq9Var.D()) {
                i6 = xtb.nc;
            } else {
                i6 = xtb.le;
            }
            int v0 = xtb.v0(i6, rq9Var.D);
            if (rq9Var.D()) {
                i7 = xtb.oc;
            } else {
                i7 = xtb.me;
            }
            int v02 = xtb.v0(i7, rq9Var.D);
            if (rq9Var.D()) {
                i8 = xtb.qc;
            } else {
                i8 = xtb.oe;
            }
            int v03 = xtb.v0(i8, rq9Var.D);
            if (rq9Var.D()) {
                i9 = xtb.qc;
            } else {
                i9 = xtb.oe;
            }
            int v04 = xtb.v0(i9, rq9Var.D);
            if (rq9Var.D()) {
                i10 = xtb.pc;
            } else {
                i10 = xtb.ne;
            }
            int v05 = xtb.v0(i10, rq9Var.D);
            c4a c4aVar = this.c0;
            c4aVar.f(v0, v02, v03, v04, v05);
            canvas.save();
            canvas.translate(this.k0, this.l0);
            c4aVar.b(canvas);
            canvas.restore();
            StaticLayout staticLayout = this.f0;
            int i13 = this.h0;
            if (staticLayout != null) {
                canvas.save();
                canvas.translate(ol.M(54.0f) + i13, ol.M(6.0f) + this.l0);
                this.f0.draw(canvas);
                canvas.restore();
            }
            if (this.e0 != null) {
                canvas.save();
                canvas.translate(ol.M(54.0f) + i13, this.l0 - ol.M(16.0f));
                this.e0.draw(canvas);
                canvas.restore();
            }
            boolean z = this.o0;
            RectF rectF = this.p0;
            if (z) {
                if (rq9Var.D()) {
                    stb stbVar = rq9Var.D;
                    if (stbVar != null) {
                        drawable = stbVar.getDrawable("drawableMsgOutMenu");
                    } else {
                        drawable = null;
                    }
                    if (drawable == null) {
                        drawable = xtb.P0("drawableMsgOutMenu");
                    }
                } else {
                    drawable = xtb.c4;
                }
                int M = (this.n0 + this.b.right) - ol.M(32.0f);
                int M2 = ol.M(7.0f);
                drawable.setBounds(M, M2, drawable.getIntrinsicWidth() + M, drawable.getIntrinsicHeight() + M2);
                drawable.draw(canvas);
                rectF.set(M - ol.M(8.0f), 0.0f, ol.M(8.0f) + drawable.getIntrinsicWidth() + M, ol.M(54.0f));
            } else {
                rectF.setEmpty();
            }
            canvas.restore();
        }
    }

    @Override
    public final boolean Z(android.view.MotionEvent r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mp9.Z(android.view.MotionEvent):boolean");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        t87 t87Var;
        t87 t87Var2 = this.Z;
        if (t87Var2 != null) {
            if (i == es7.h2) {
                m0(true);
            } else if (i != es7.f2 && i != es7.g2) {
                if (i == es7.e2 && t87Var2.e1() == ((Integer) objArr[0]).intValue() && (t87Var = MediaController.y().v0) != null) {
                    t87Var2.b0 = t87Var.b0;
                    t87Var2.i0 = t87Var.i0;
                    t87Var2.j0 = t87Var.j0;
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
        rq9 rq9Var;
        ld2 ld2Var;
        fd2 fd2Var;
        if (this.a0 != null && (ld2Var = (rq9Var = this.a).E) != null && (fd2Var = rq9Var.F) != null && fd2Var.W1(ld2Var)) {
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
        rq9 rq9Var = this.a;
        this.n0 = this.c + rq9Var.S + rq9Var.T;
        this.o0 = j0();
        int M = ol.M(50.0f) + this.h0;
        int i = this.j0;
        int i2 = M + i;
        this.k0 = i2;
        int i3 = this.n0 - i2;
        if (this.o0) {
            f = 42.0f;
        } else {
            f = 18.0f;
        }
        this.m0 = z00.d(f, i3, 0);
        t87 t87Var = this.Z;
        if (t87Var != null) {
            str = t87Var.w1(false);
        } else {
            str = null;
        }
        if (t87Var != null) {
            str2 = t87Var.y1(false);
        } else {
            str2 = null;
        }
        boolean isEmpty = TextUtils.isEmpty(str2);
        int i4 = this.i0;
        if (isEmpty && TextUtils.isEmpty(str)) {
            this.e0 = null;
            this.l0 = ((i - ol.M(30.0f)) / 2) + i4;
        } else {
            if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
                spannableStringBuilder = new SpannableStringBuilder(jg4.p(str, " - ", str2));
            } else if (!TextUtils.isEmpty(str2)) {
                spannableStringBuilder = new SpannableStringBuilder(str2);
            } else {
                spannableStringBuilder = new SpannableStringBuilder(str);
            }
            if (!TextUtils.isEmpty(str)) {
                spannableStringBuilder.setSpan(new zdc(ol.o()), 0, str.length(), 18);
            }
            this.d0.setTextSize(ol.M(16.0f));
            int M2 = ol.M(50.0f) + this.m0;
            this.e0 = new StaticLayout(TextUtils.ellipsize(spannableStringBuilder, xtb.O2, M2, TextUtils.TruncateAt.END), this.d0, M2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.l0 = ol.M(11.0f) + ((i - ol.M(30.0f)) / 2) + i4;
        }
        this.c0.h(this.m0, ol.M(30.0f));
    }

    public final void m0(boolean z) {
        File L;
        boolean z2;
        int i = this.a.a;
        TLRPC.Document document = this.a0;
        String s = qe4.s(null, document);
        byte b = 1;
        if (document == null) {
            L = null;
        } else {
            qe4.H(i);
            L = qe4.L(document, null, true, true);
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
        t87 t87Var = this.Z;
        if (z2) {
            ms3.q(i).v(this);
            if (MediaController.y().G(t87Var) && !MediaController.y().F()) {
                this.q0 = (byte) 1;
            } else {
                this.q0 = (byte) 0;
            }
            radialProgress2.setIcon(k0(), false, z);
        } else {
            ms3.q(i).a(s, null, this);
            if (mka.w0 && t87Var != null && t87Var.I3() && !t87.R5(t87Var.k) && !uh3.B(t87.B0(t87Var.k))) {
                if (!MediaController.y().G(t87Var) || MediaController.y().F()) {
                    b = 0;
                }
                this.q0 = b;
                radialProgress2.setIcon(k0(), false, z);
            } else {
                float f = 0.0f;
                if (!qe4.H(i).U(s)) {
                    this.q0 = (byte) 2;
                    radialProgress2.o(z, 0.0f);
                    radialProgress2.setIcon(k0(), false, z);
                } else {
                    this.q0 = (byte) 3;
                    Float s2 = cr5.z().s(s);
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
        t87 t87Var;
        int i;
        int i2;
        TLRPC.Document document = this.a0;
        if (document != null && (t87Var = this.Z) != null) {
            c4a c4aVar = this.c0;
            if (!c4aVar.e) {
                c4aVar.g(t87Var.b0);
            }
            if (MediaController.y().G(t87Var)) {
                i = t87Var.i0;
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
            String h0 = ol.h0(i, false, false);
            String str = this.g0;
            TextPaint textPaint = this.d0;
            if (str == null || !str.equals(h0)) {
                this.g0 = h0;
                textPaint.setTextSize(ol.M(16.0f));
                this.f0 = new StaticLayout(h0, textPaint, (int) Math.ceil(textPaint.measureText(h0)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            }
            rq9 rq9Var = this.a;
            if (rq9Var.D()) {
                i2 = xtb.Wc;
            } else {
                i2 = xtb.Vc;
            }
            textPaint.setColor(xtb.v0(i2, rq9Var.D));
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
