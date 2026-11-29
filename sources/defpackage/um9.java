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
public final class um9 extends vm9 implements qr3, kp7 {
    public final s67 X;
    public final TLRPC.Document Y;
    public final RadialProgress2 Z;
    public final k1a a0;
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

    public um9(zn9 zn9Var, Rect rect, int i, TL_iv.pageBlockAudio pageblockaudio) {
        super(zn9Var, rect, i);
        TLRPC.Document document;
        this.b0 = new TextPaint(1);
        int L = hm.L(16.0f);
        this.f0 = L;
        int L2 = hm.L(9.0f);
        this.g0 = L2;
        int L3 = hm.L(44.0f);
        this.h0 = L3;
        this.l0 = -1;
        this.n0 = new RectF();
        s67 s67Var = (s67) zn9Var.m.get(pageblockaudio);
        this.X = s67Var;
        if (s67Var != null) {
            document = s67Var.F0();
        } else {
            document = null;
        }
        this.Y = document;
        this.r0 = sr3.q(zn9Var.a).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(null, null);
        this.Z = radialProgress2;
        radialProgress2.setCircleRadius(hm.L(24.0f));
        radialProgress2.p(L, L2, L + L3, L3 + L2);
        k1a k1aVar = new k1a(null);
        this.a0 = k1aVar;
        k1aVar.h = new y89(this, (byte) 9);
        j0();
        k0(false);
    }

    @Override
    public final void A(boolean z) {
        k0(true);
    }

    @Override
    public final int I() {
        return J();
    }

    @Override
    public final void N(String str) {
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
        zn9 zn9Var = this.a;
        int i = zn9Var.a;
        int i2 = zn9Var.a;
        op7.f(i).b(this, op7.h2);
        op7.f(i2).b(this, op7.f2);
        op7.f(i2).b(this, op7.g2);
        op7.f(i2).b(this, op7.e2);
    }

    @Override
    public final void U() {
        zn9 zn9Var = this.a;
        sr3.q(zn9Var.a).v(this);
        int i = zn9Var.a;
        op7.f(i).n(this, op7.h2);
        op7.f(i).n(this, op7.f2);
        op7.f(i).n(this, op7.g2);
        op7.f(i).n(this, op7.e2);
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
            zn9 zn9Var = this.a;
            if (i11 != i12 + zn9Var.S + zn9Var.T || this.m0 != h0()) {
                j0();
            }
            canvas.save();
            canvas.translate(-zn9Var.S, 0.0f);
            if (zn9Var.D()) {
                i = brb.Ec;
            } else {
                i = brb.Ze;
            }
            if (zn9Var.D()) {
                i2 = brb.Fc;
            } else {
                i2 = brb.af;
            }
            if (zn9Var.D()) {
                i3 = brb.Gb;
            } else {
                i3 = brb.ld;
            }
            if (zn9Var.D()) {
                i4 = brb.Hb;
            } else {
                i4 = brb.md;
            }
            RadialProgress2 radialProgress2 = this.Z;
            radialProgress2.g(i, i2, i3, i4);
            if (zn9Var.D()) {
                i5 = brb.uc;
            } else {
                i5 = brb.se;
            }
            radialProgress2.d = brb.v0(i5, zn9Var.D);
            radialProgress2.draw(canvas);
            if (zn9Var.D()) {
                i6 = brb.nc;
            } else {
                i6 = brb.le;
            }
            int v0 = brb.v0(i6, zn9Var.D);
            if (zn9Var.D()) {
                i7 = brb.oc;
            } else {
                i7 = brb.me;
            }
            int v02 = brb.v0(i7, zn9Var.D);
            if (zn9Var.D()) {
                i8 = brb.qc;
            } else {
                i8 = brb.oe;
            }
            int v03 = brb.v0(i8, zn9Var.D);
            if (zn9Var.D()) {
                i9 = brb.qc;
            } else {
                i9 = brb.oe;
            }
            int v04 = brb.v0(i9, zn9Var.D);
            if (zn9Var.D()) {
                i10 = brb.pc;
            } else {
                i10 = brb.ne;
            }
            int v05 = brb.v0(i10, zn9Var.D);
            k1a k1aVar = this.a0;
            k1aVar.f(v0, v02, v03, v04, v05);
            canvas.save();
            canvas.translate(this.i0, this.j0);
            k1aVar.b(canvas);
            canvas.restore();
            StaticLayout staticLayout = this.d0;
            int i13 = this.f0;
            if (staticLayout != null) {
                canvas.save();
                canvas.translate(hm.L(54.0f) + i13, hm.L(6.0f) + this.j0);
                this.d0.draw(canvas);
                canvas.restore();
            }
            if (this.c0 != null) {
                canvas.save();
                canvas.translate(hm.L(54.0f) + i13, this.j0 - hm.L(16.0f));
                this.c0.draw(canvas);
                canvas.restore();
            }
            boolean z = this.m0;
            RectF rectF = this.n0;
            if (z) {
                if (zn9Var.D()) {
                    wqb wqbVar = zn9Var.D;
                    if (wqbVar != null) {
                        drawable = wqbVar.getDrawable("drawableMsgOutMenu");
                    } else {
                        drawable = null;
                    }
                    if (drawable == null) {
                        drawable = brb.P0("drawableMsgOutMenu");
                    }
                } else {
                    drawable = brb.c4;
                }
                int L = (this.l0 + this.b.right) - hm.L(32.0f);
                int L2 = hm.L(7.0f);
                drawable.setBounds(L, L2, drawable.getIntrinsicWidth() + L, drawable.getIntrinsicHeight() + L2);
                drawable.draw(canvas);
                rectF.set(L - hm.L(8.0f), 0.0f, hm.L(8.0f) + drawable.getIntrinsicWidth() + L, hm.L(54.0f));
            } else {
                rectF.setEmpty();
            }
            canvas.restore();
        }
    }

    @Override
    public final boolean X(android.view.MotionEvent r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.um9.X(android.view.MotionEvent):boolean");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        s67 s67Var;
        s67 s67Var2 = this.X;
        if (s67Var2 != null) {
            if (i == op7.h2) {
                k0(true);
            } else if (i != op7.f2 && i != op7.g2) {
                if (i == op7.e2 && s67Var2.e1() == ((Integer) objArr[0]).intValue() && (s67Var = MediaController.z().v0) != null) {
                    s67Var2.b0 = s67Var.b0;
                    s67Var2.i0 = s67Var.i0;
                    s67Var2.j0 = s67Var.j0;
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

    @Override
    public final void h(long j, long j2) {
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

    public final boolean h0() {
        zn9 zn9Var;
        bd2 bd2Var;
        vc2 vc2Var;
        if (this.Y != null && (bd2Var = (zn9Var = this.a).E) != null && (vc2Var = zn9Var.F) != null && vc2Var.W1(bd2Var)) {
            return true;
        }
        return false;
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
        zn9 zn9Var = this.a;
        this.l0 = this.c + zn9Var.S + zn9Var.T;
        this.m0 = h0();
        int L = hm.L(50.0f) + this.f0;
        int i = this.h0;
        int i2 = L + i;
        this.i0 = i2;
        int i3 = this.l0 - i2;
        if (this.m0) {
            f = 42.0f;
        } else {
            f = 18.0f;
        }
        this.k0 = b10.d(f, i3, 0);
        s67 s67Var = this.X;
        if (s67Var != null) {
            str = s67Var.w1(false);
        } else {
            str = null;
        }
        if (s67Var != null) {
            str2 = s67Var.y1(false);
        } else {
            str2 = null;
        }
        boolean isEmpty = TextUtils.isEmpty(str2);
        int i4 = this.g0;
        if (isEmpty && TextUtils.isEmpty(str)) {
            this.c0 = null;
            this.j0 = ((i - hm.L(30.0f)) / 2) + i4;
        } else {
            if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
                spannableStringBuilder = new SpannableStringBuilder(te4.p(str, " - ", str2));
            } else if (!TextUtils.isEmpty(str2)) {
                spannableStringBuilder = new SpannableStringBuilder(str2);
            } else {
                spannableStringBuilder = new SpannableStringBuilder(str);
            }
            if (!TextUtils.isEmpty(str)) {
                spannableStringBuilder.setSpan(new bbc(hm.o()), 0, str.length(), 18);
            }
            this.b0.setTextSize(hm.L(16.0f));
            int L2 = hm.L(50.0f) + this.k0;
            this.c0 = new StaticLayout(TextUtils.ellipsize(spannableStringBuilder, brb.O2, L2, TextUtils.TruncateAt.END), this.b0, L2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.j0 = hm.L(11.0f) + ((i - hm.L(30.0f)) / 2) + i4;
        }
        this.a0.h(this.k0, hm.L(30.0f));
    }

    public final void k0(boolean z) {
        File J;
        boolean z2;
        int i = this.a.a;
        TLRPC.Document document = this.Y;
        String r = ad4.r(null, document);
        byte b = 1;
        if (document == null) {
            J = null;
        } else {
            ad4.G(i);
            J = ad4.J(document, null, true, true);
        }
        if (J != null && J.exists()) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean isEmpty = TextUtils.isEmpty(r);
        RadialProgress2 radialProgress2 = this.Z;
        if (isEmpty) {
            radialProgress2.setIcon(4, false, false);
            return;
        }
        s67 s67Var = this.X;
        if (z2) {
            sr3.q(i).v(this);
            if (MediaController.z().H(s67Var) && !MediaController.z().G()) {
                this.o0 = (byte) 1;
            } else {
                this.o0 = (byte) 0;
            }
            radialProgress2.setIcon(i0(), false, z);
        } else {
            sr3.q(i).a(r, null, this);
            if (rha.x0 && s67Var != null && s67Var.I3() && !s67.Q5(s67Var.k) && !fh3.B(s67.B0(s67Var.k))) {
                if (!MediaController.z().H(s67Var) || MediaController.z().G()) {
                    b = 0;
                }
                this.o0 = b;
                radialProgress2.setIcon(i0(), false, z);
            } else {
                float f = 0.0f;
                if (!ad4.G(i).S(r)) {
                    this.o0 = (byte) 2;
                    radialProgress2.o(z, 0.0f);
                    radialProgress2.setIcon(i0(), false, z);
                } else {
                    this.o0 = (byte) 3;
                    Float s = dp5.z().s(r);
                    if (s != null) {
                        f = s.floatValue();
                    }
                    radialProgress2.o(z, f);
                    radialProgress2.setIcon(i0(), true, z);
                }
            }
        }
        l0();
    }

    public final void l0() {
        s67 s67Var;
        int i;
        int i2;
        TLRPC.Document document = this.Y;
        if (document != null && (s67Var = this.X) != null) {
            k1a k1aVar = this.a0;
            if (!k1aVar.e) {
                k1aVar.g(s67Var.b0);
            }
            if (MediaController.z().H(s67Var)) {
                i = s67Var.i0;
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
            String g0 = hm.g0(i, false, false);
            String str = this.e0;
            TextPaint textPaint = this.b0;
            if (str == null || !str.equals(g0)) {
                this.e0 = g0;
                textPaint.setTextSize(hm.L(16.0f));
                this.d0 = new StaticLayout(g0, textPaint, (int) Math.ceil(textPaint.measureText(g0)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            }
            zn9 zn9Var = this.a;
            if (zn9Var.D()) {
                i2 = brb.Wc;
            } else {
                i2 = brb.Vc;
            }
            textPaint.setColor(brb.v0(i2, zn9Var.D));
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
