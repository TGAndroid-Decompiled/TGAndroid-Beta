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
public final class km9 extends lm9 implements tq3, ap7 {
    public final y57 X;
    public final TLRPC.Document Y;
    public final RadialProgress2 Z;
    public final c1a a0;
    public final TextPaint b0;
    public StaticLayout c0;
    public StaticLayout d0;
    public String e0;
    public final int f0;
    public final int g0;
    public final int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    public boolean m0;
    public final RectF n0;
    public byte o0;
    public boolean p0;
    public boolean q0;
    public final int r0;

    public km9(pn9 pn9Var, Rect rect, int i, TL_iv.pageBlockAudio pageblockaudio) {
        super(pn9Var, rect, i);
        TLRPC.Document document;
        this.b0 = new TextPaint(1);
        int M = gl.M(16.0f);
        this.f0 = M;
        int M2 = gl.M(9.0f);
        this.g0 = M2;
        int M3 = gl.M(44.0f);
        this.h0 = M3;
        this.l0 = -1;
        this.n0 = new RectF();
        y57 y57Var = (y57) pn9Var.m.get(pageblockaudio);
        this.X = y57Var;
        if (y57Var != null) {
            document = y57Var.F0();
        } else {
            document = null;
        }
        this.Y = document;
        this.r0 = vq3.q(pn9Var.a).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(null, null);
        this.Z = radialProgress2;
        radialProgress2.setCircleRadius(gl.M(24.0f));
        radialProgress2.p(M, M2, M + M3, M3 + M2);
        c1a c1aVar = new c1a(null);
        this.a0 = c1aVar;
        c1aVar.h = new ud9(this, (byte) 7);
        j0();
        k0(false);
    }

    @Override
    public final void B(boolean z) {
        k0(true);
    }

    @Override
    public final int I() {
        return J();
    }

    @Override
    public final void M(String str) {
        this.Z.o(true, 1.0f);
        k0(true);
    }

    @Override
    public final boolean P() {
        return this.a0.e;
    }

    @Override
    public final void S() {
        View view = this.W;
        if (view != null) {
            this.Z.m(view);
            this.a0.s = this.W;
        }
        k0(false);
        pn9 pn9Var = this.a;
        int i = pn9Var.a;
        int i2 = pn9Var.a;
        ep7.f(i).b(this, ep7.h2);
        ep7.f(i2).b(this, ep7.f2);
        ep7.f(i2).b(this, ep7.g2);
        ep7.f(i2).b(this, ep7.e2);
    }

    @Override
    public final void U() {
        pn9 pn9Var = this.a;
        vq3.q(pn9Var.a).v(this);
        int i = pn9Var.a;
        ep7.f(i).n(this, ep7.h2);
        ep7.f(i).n(this, ep7.f2);
        ep7.f(i).n(this, ep7.g2);
        ep7.f(i).n(this, ep7.e2);
    }

    @Override
    public final void V(Canvas canvas) {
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
        if (this.X != null && this.Y != null) {
            int i11 = this.l0;
            int i12 = this.c;
            pn9 pn9Var = this.a;
            if (i11 != i12 + pn9Var.S + pn9Var.T || this.m0 != h0()) {
                j0();
            }
            canvas.save();
            canvas.translate(-pn9Var.S, 0.0f);
            if (pn9Var.D()) {
                i = pqb.Ec;
            } else {
                i = pqb.Ze;
            }
            if (pn9Var.D()) {
                i2 = pqb.Fc;
            } else {
                i2 = pqb.af;
            }
            if (pn9Var.D()) {
                i3 = pqb.Gb;
            } else {
                i3 = pqb.ld;
            }
            if (pn9Var.D()) {
                i4 = pqb.Hb;
            } else {
                i4 = pqb.md;
            }
            RadialProgress2 radialProgress2 = this.Z;
            radialProgress2.g(i, i2, i3, i4);
            if (pn9Var.D()) {
                i5 = pqb.uc;
            } else {
                i5 = pqb.se;
            }
            radialProgress2.d = pqb.v0(i5, pn9Var.D);
            radialProgress2.draw(canvas);
            if (pn9Var.D()) {
                i6 = pqb.nc;
            } else {
                i6 = pqb.le;
            }
            int v0 = pqb.v0(i6, pn9Var.D);
            if (pn9Var.D()) {
                i7 = pqb.oc;
            } else {
                i7 = pqb.me;
            }
            int v02 = pqb.v0(i7, pn9Var.D);
            if (pn9Var.D()) {
                i8 = pqb.qc;
            } else {
                i8 = pqb.oe;
            }
            int v03 = pqb.v0(i8, pn9Var.D);
            if (pn9Var.D()) {
                i9 = pqb.qc;
            } else {
                i9 = pqb.oe;
            }
            int v04 = pqb.v0(i9, pn9Var.D);
            if (pn9Var.D()) {
                i10 = pqb.pc;
            } else {
                i10 = pqb.ne;
            }
            int v05 = pqb.v0(i10, pn9Var.D);
            c1a c1aVar = this.a0;
            c1aVar.f(v0, v02, v03, v04, v05);
            canvas.save();
            canvas.translate(this.i0, this.j0);
            c1aVar.b(canvas);
            canvas.restore();
            StaticLayout staticLayout = this.d0;
            int i13 = this.f0;
            if (staticLayout != null) {
                canvas.save();
                canvas.translate(gl.M(54.0f) + i13, gl.M(6.0f) + this.j0);
                this.d0.draw(canvas);
                canvas.restore();
            }
            if (this.c0 != null) {
                canvas.save();
                canvas.translate(gl.M(54.0f) + i13, this.j0 - gl.M(16.0f));
                this.c0.draw(canvas);
                canvas.restore();
            }
            boolean z = this.m0;
            RectF rectF = this.n0;
            if (z) {
                if (pn9Var.D()) {
                    kqb kqbVar = pn9Var.D;
                    if (kqbVar != null) {
                        drawable = kqbVar.getDrawable("drawableMsgOutMenu");
                    } else {
                        drawable = null;
                    }
                    if (drawable == null) {
                        drawable = pqb.P0("drawableMsgOutMenu");
                    }
                } else {
                    drawable = pqb.c4;
                }
                int M = (this.l0 + this.b.right) - gl.M(32.0f);
                int M2 = gl.M(7.0f);
                drawable.setBounds(M, M2, drawable.getIntrinsicWidth() + M, drawable.getIntrinsicHeight() + M2);
                drawable.draw(canvas);
                rectF.set(M - gl.M(8.0f), 0.0f, gl.M(8.0f) + drawable.getIntrinsicWidth() + M, gl.M(54.0f));
            } else {
                rectF.setEmpty();
            }
            canvas.restore();
        }
    }

    @Override
    public final boolean X(android.view.MotionEvent r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.km9.X(android.view.MotionEvent):boolean");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        y57 y57Var;
        y57 y57Var2 = this.X;
        if (y57Var2 != null) {
            if (i == ep7.h2) {
                k0(true);
            } else if (i != ep7.f2 && i != ep7.g2) {
                if (i == ep7.e2 && y57Var2.e1() == ((Integer) objArr[0]).intValue() && (y57Var = MediaController.z().v0) != null) {
                    y57Var2.b0 = y57Var.b0;
                    y57Var2.i0 = y57Var.i0;
                    y57Var2.j0 = y57Var.j0;
                    l0();
                }
            } else {
                k0(true);
            }
        }
    }

    @Override
    public final int getObserverTag() {
        return this.r0;
    }

    public final boolean h0() {
        pn9 pn9Var;
        ec2 ec2Var;
        yb2 yb2Var;
        if (this.Y != null && (ec2Var = (pn9Var = this.a).E) != null && (yb2Var = pn9Var.F) != null && yb2Var.W1(ec2Var)) {
            return true;
        }
        return false;
    }

    @Override
    public final void i(long j, long j2) {
        float f;
        if (j2 <= 0) {
            f = 0.0f;
        } else {
            f = ((float) j) / ((float) j2);
        }
        this.Z.o(true, Math.min(1.0f, f));
        if (this.o0 != 3) {
            k0(true);
        }
    }

    public final int i0() {
        byte b = this.o0;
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

    public final void j0() {
        float f;
        String str;
        String str2;
        SpannableStringBuilder spannableStringBuilder;
        pn9 pn9Var = this.a;
        this.l0 = this.c + pn9Var.S + pn9Var.T;
        this.m0 = h0();
        int M = gl.M(50.0f) + this.f0;
        int i = this.h0;
        int i2 = M + i;
        this.i0 = i2;
        int i3 = this.l0 - i2;
        if (this.m0) {
            f = 42.0f;
        } else {
            f = 18.0f;
        }
        this.k0 = b00.d(f, i3, 0);
        y57 y57Var = this.X;
        if (y57Var != null) {
            str = y57Var.w1(false);
        } else {
            str = null;
        }
        if (y57Var != null) {
            str2 = y57Var.y1(false);
        } else {
            str2 = null;
        }
        boolean isEmpty = TextUtils.isEmpty(str2);
        int i4 = this.g0;
        if (isEmpty && TextUtils.isEmpty(str)) {
            this.c0 = null;
            this.j0 = ((i - gl.M(30.0f)) / 2) + i4;
        } else {
            if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
                spannableStringBuilder = new SpannableStringBuilder(me4.p(str, " - ", str2));
            } else if (!TextUtils.isEmpty(str2)) {
                spannableStringBuilder = new SpannableStringBuilder(str2);
            } else {
                spannableStringBuilder = new SpannableStringBuilder(str);
            }
            if (!TextUtils.isEmpty(str)) {
                spannableStringBuilder.setSpan(new qac(gl.o()), 0, str.length(), 18);
            }
            this.b0.setTextSize(gl.M(16.0f));
            int M2 = gl.M(50.0f) + this.k0;
            this.c0 = new StaticLayout(TextUtils.ellipsize(spannableStringBuilder, pqb.O2, M2, TextUtils.TruncateAt.END), this.b0, M2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.j0 = gl.M(11.0f) + ((i - gl.M(30.0f)) / 2) + i4;
        }
        this.a0.h(this.k0, gl.M(30.0f));
    }

    public final void k0(boolean z) {
        File K;
        boolean z2;
        int i = this.a.a;
        TLRPC.Document document = this.Y;
        String s = tc4.s(null, document);
        byte b = 1;
        if (document == null) {
            K = null;
        } else {
            tc4.H(i);
            K = tc4.K(document, null, true, true);
        }
        if (K != null && K.exists()) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean isEmpty = TextUtils.isEmpty(s);
        RadialProgress2 radialProgress2 = this.Z;
        if (isEmpty) {
            radialProgress2.setIcon(4, false, false);
            return;
        }
        y57 y57Var = this.X;
        if (z2) {
            vq3.q(i).v(this);
            if (MediaController.z().H(y57Var) && !MediaController.z().G()) {
                this.o0 = (byte) 1;
            } else {
                this.o0 = (byte) 0;
            }
            radialProgress2.setIcon(i0(), false, z);
        } else {
            vq3.q(i).a(s, null, this);
            if (kha.x0 && y57Var != null && y57Var.I3() && !y57.Q5(y57Var.k) && !fg3.B(y57.B0(y57Var.k))) {
                if (!MediaController.z().H(y57Var) || MediaController.z().G()) {
                    b = 0;
                }
                this.o0 = b;
                radialProgress2.setIcon(i0(), false, z);
            } else {
                float f = 0.0f;
                if (!tc4.H(i).T(s)) {
                    this.o0 = (byte) 2;
                    radialProgress2.o(z, 0.0f);
                    radialProgress2.setIcon(i0(), false, z);
                } else {
                    this.o0 = (byte) 3;
                    Float s2 = ho5.z().s(s);
                    if (s2 != null) {
                        f = s2.floatValue();
                    }
                    radialProgress2.o(z, f);
                    radialProgress2.setIcon(i0(), true, z);
                }
            }
        }
        l0();
    }

    public final void l0() {
        y57 y57Var;
        int i;
        int i2;
        TLRPC.Document document = this.Y;
        if (document != null && (y57Var = this.X) != null) {
            c1a c1aVar = this.a0;
            if (!c1aVar.e) {
                c1aVar.g(y57Var.b0);
            }
            if (MediaController.z().H(y57Var)) {
                i = y57Var.i0;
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
            String h0 = gl.h0(i, false, false);
            String str = this.e0;
            TextPaint textPaint = this.b0;
            if (str == null || !str.equals(h0)) {
                this.e0 = h0;
                textPaint.setTextSize(gl.M(16.0f));
                this.d0 = new StaticLayout(h0, textPaint, (int) Math.ceil(textPaint.measureText(h0)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            }
            pn9 pn9Var = this.a;
            if (pn9Var.D()) {
                i2 = pqb.Wc;
            } else {
                i2 = pqb.Vc;
            }
            textPaint.setColor(pqb.v0(i2, pn9Var.D));
            View view = this.W;
            if (view != null) {
                view.invalidate();
            }
        }
    }

    @Override
    public final void l(long j, long j2) {
    }
}
