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
public final class qq9 extends rq9 implements ms3, nt7 {
    public final e97 Z;
    public final TLRPC.Document a0;
    public final RadialProgress2 b0;
    public final k5a c0;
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

    public qq9(vr9 vr9Var, Rect rect, int i, TL_iv.pageBlockAudio pageblockaudio) {
        super(vr9Var, rect, i);
        TLRPC.Document document;
        this.d0 = new TextPaint(1);
        int M = pl.M(16.0f);
        this.h0 = M;
        int M2 = pl.M(9.0f);
        this.i0 = M2;
        int M3 = pl.M(44.0f);
        this.j0 = M3;
        this.n0 = -1;
        this.p0 = new RectF();
        e97 e97Var = (e97) vr9Var.m.get(pageblockaudio);
        this.Z = e97Var;
        if (e97Var != null) {
            document = e97Var.F0();
        } else {
            document = null;
        }
        this.a0 = document;
        this.t0 = os3.q(vr9Var.a).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(null, null);
        this.b0 = radialProgress2;
        radialProgress2.setCircleRadius(pl.M(24.0f));
        radialProgress2.p(M, M2, M + M3, M3 + M2);
        k5a k5aVar = new k5a(null);
        this.c0 = k5aVar;
        k5aVar.h = new pl9(this, (byte) 6);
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
        vr9 vr9Var = this.a;
        int i = vr9Var.a;
        int i2 = vr9Var.a;
        rt7.f(i).b(this, rt7.j2);
        rt7.f(i2).b(this, rt7.h2);
        rt7.f(i2).b(this, rt7.i2);
        rt7.f(i2).b(this, rt7.g2);
    }

    @Override
    public final void W() {
        vr9 vr9Var = this.a;
        os3.q(vr9Var.a).v(this);
        int i = vr9Var.a;
        rt7.f(i).n(this, rt7.j2);
        rt7.f(i).n(this, rt7.h2);
        rt7.f(i).n(this, rt7.i2);
        rt7.f(i).n(this, rt7.g2);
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
            vr9 vr9Var = this.a;
            if (i11 != i12 + vr9Var.S + vr9Var.T || this.o0 != j0()) {
                l0();
            }
            canvas.save();
            canvas.translate(-vr9Var.S, 0.0f);
            if (vr9Var.D()) {
                i = lvb.Ec;
            } else {
                i = lvb.Ze;
            }
            if (vr9Var.D()) {
                i2 = lvb.Fc;
            } else {
                i2 = lvb.af;
            }
            if (vr9Var.D()) {
                i3 = lvb.Gb;
            } else {
                i3 = lvb.ld;
            }
            if (vr9Var.D()) {
                i4 = lvb.Hb;
            } else {
                i4 = lvb.md;
            }
            RadialProgress2 radialProgress2 = this.b0;
            radialProgress2.g(i, i2, i3, i4);
            if (vr9Var.D()) {
                i5 = lvb.uc;
            } else {
                i5 = lvb.se;
            }
            radialProgress2.d = lvb.v0(i5, vr9Var.D);
            radialProgress2.draw(canvas);
            if (vr9Var.D()) {
                i6 = lvb.nc;
            } else {
                i6 = lvb.le;
            }
            int v0 = lvb.v0(i6, vr9Var.D);
            if (vr9Var.D()) {
                i7 = lvb.oc;
            } else {
                i7 = lvb.me;
            }
            int v02 = lvb.v0(i7, vr9Var.D);
            if (vr9Var.D()) {
                i8 = lvb.qc;
            } else {
                i8 = lvb.oe;
            }
            int v03 = lvb.v0(i8, vr9Var.D);
            if (vr9Var.D()) {
                i9 = lvb.qc;
            } else {
                i9 = lvb.oe;
            }
            int v04 = lvb.v0(i9, vr9Var.D);
            if (vr9Var.D()) {
                i10 = lvb.pc;
            } else {
                i10 = lvb.ne;
            }
            int v05 = lvb.v0(i10, vr9Var.D);
            k5a k5aVar = this.c0;
            k5aVar.f(v0, v02, v03, v04, v05);
            canvas.save();
            canvas.translate(this.k0, this.l0);
            k5aVar.b(canvas);
            canvas.restore();
            StaticLayout staticLayout = this.f0;
            int i13 = this.h0;
            if (staticLayout != null) {
                canvas.save();
                canvas.translate(pl.M(54.0f) + i13, pl.M(6.0f) + this.l0);
                this.f0.draw(canvas);
                canvas.restore();
            }
            if (this.e0 != null) {
                canvas.save();
                canvas.translate(pl.M(54.0f) + i13, this.l0 - pl.M(16.0f));
                this.e0.draw(canvas);
                canvas.restore();
            }
            boolean z = this.o0;
            RectF rectF = this.p0;
            if (z) {
                if (vr9Var.D()) {
                    hvb hvbVar = vr9Var.D;
                    if (hvbVar != null) {
                        drawable = hvbVar.getDrawable("drawableMsgOutMenu");
                    } else {
                        drawable = null;
                    }
                    if (drawable == null) {
                        drawable = lvb.P0("drawableMsgOutMenu");
                    }
                } else {
                    drawable = lvb.c4;
                }
                int M = (this.n0 + this.b.right) - pl.M(32.0f);
                int M2 = pl.M(7.0f);
                drawable.setBounds(M, M2, drawable.getIntrinsicWidth() + M, drawable.getIntrinsicHeight() + M2);
                drawable.draw(canvas);
                rectF.set(M - pl.M(8.0f), 0.0f, pl.M(8.0f) + drawable.getIntrinsicWidth() + M, pl.M(54.0f));
            } else {
                rectF.setEmpty();
            }
            canvas.restore();
        }
    }

    @Override
    public final boolean Z(android.view.MotionEvent r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qq9.Z(android.view.MotionEvent):boolean");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        e97 e97Var;
        e97 e97Var2 = this.Z;
        if (e97Var2 != null) {
            if (i == rt7.j2) {
                m0(true);
            } else if (i != rt7.h2 && i != rt7.i2) {
                if (i == rt7.g2 && e97Var2.f1() == ((Integer) objArr[0]).intValue() && (e97Var = MediaController.z().v0) != null) {
                    e97Var2.b0 = e97Var.b0;
                    e97Var2.i0 = e97Var.i0;
                    e97Var2.j0 = e97Var.j0;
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
    public final void i(long j, long j2) {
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
        vr9 vr9Var;
        ld2 ld2Var;
        fd2 fd2Var;
        if (this.a0 != null && (ld2Var = (vr9Var = this.a).E) != null && (fd2Var = vr9Var.F) != null && fd2Var.X1(ld2Var)) {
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
        vr9 vr9Var = this.a;
        this.n0 = this.c + vr9Var.S + vr9Var.T;
        this.o0 = j0();
        int M = pl.M(50.0f) + this.h0;
        int i = this.j0;
        int i2 = M + i;
        this.k0 = i2;
        int i3 = this.n0 - i2;
        if (this.o0) {
            f = 42.0f;
        } else {
            f = 18.0f;
        }
        this.m0 = a10.d(f, i3, 0);
        e97 e97Var = this.Z;
        if (e97Var != null) {
            str = e97Var.x1(false);
        } else {
            str = null;
        }
        if (e97Var != null) {
            str2 = e97Var.z1(false);
        } else {
            str2 = null;
        }
        boolean isEmpty = TextUtils.isEmpty(str2);
        int i4 = this.i0;
        if (isEmpty && TextUtils.isEmpty(str)) {
            this.e0 = null;
            this.l0 = ((i - pl.M(30.0f)) / 2) + i4;
        } else {
            if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
                spannableStringBuilder = new SpannableStringBuilder(tg4.q(str, " - ", str2));
            } else if (!TextUtils.isEmpty(str2)) {
                spannableStringBuilder = new SpannableStringBuilder(str2);
            } else {
                spannableStringBuilder = new SpannableStringBuilder(str);
            }
            if (!TextUtils.isEmpty(str)) {
                spannableStringBuilder.setSpan(new ofc(pl.o()), 0, str.length(), 18);
            }
            this.d0.setTextSize(pl.M(16.0f));
            int M2 = pl.M(50.0f) + this.m0;
            this.e0 = new StaticLayout(TextUtils.ellipsize(spannableStringBuilder, lvb.O2, M2, TextUtils.TruncateAt.END), this.d0, M2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.l0 = pl.M(11.0f) + ((i - pl.M(30.0f)) / 2) + i4;
        }
        this.c0.h(this.m0, pl.M(30.0f));
    }

    public final void m0(boolean z) {
        File L;
        boolean z2;
        int i = this.a.a;
        TLRPC.Document document = this.a0;
        String s = ze4.s(null, document);
        byte b = 1;
        if (document == null) {
            L = null;
        } else {
            ze4.H(i);
            L = ze4.L(document, null, true, true);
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
        e97 e97Var = this.Z;
        if (z2) {
            os3.q(i).v(this);
            if (MediaController.z().H(e97Var) && !MediaController.z().G()) {
                this.q0 = (byte) 1;
            } else {
                this.q0 = (byte) 0;
            }
            radialProgress2.setIcon(k0(), false, z);
        } else {
            os3.q(i).a(s, null, this);
            if (tla.w0 && e97Var != null && e97Var.J3() && !e97.S5(e97Var.k) && !uh3.B(e97.B0(e97Var.k))) {
                if (!MediaController.z().H(e97Var) || MediaController.z().G()) {
                    b = 0;
                }
                this.q0 = b;
                radialProgress2.setIcon(k0(), false, z);
            } else {
                float f = 0.0f;
                if (!ze4.H(i).U(s)) {
                    this.q0 = (byte) 2;
                    radialProgress2.o(z, 0.0f);
                    radialProgress2.setIcon(k0(), false, z);
                } else {
                    this.q0 = (byte) 3;
                    Float s2 = kr5.z().s(s);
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
        e97 e97Var;
        int i;
        int i2;
        TLRPC.Document document = this.a0;
        if (document != null && (e97Var = this.Z) != null) {
            k5a k5aVar = this.c0;
            if (!k5aVar.e) {
                k5aVar.g(e97Var.b0);
            }
            if (MediaController.z().H(e97Var)) {
                i = e97Var.i0;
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
            String h0 = pl.h0(i, false, false);
            String str = this.g0;
            TextPaint textPaint = this.d0;
            if (str == null || !str.equals(h0)) {
                this.g0 = h0;
                textPaint.setTextSize(pl.M(16.0f));
                this.f0 = new StaticLayout(h0, textPaint, (int) Math.ceil(textPaint.measureText(h0)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            }
            vr9 vr9Var = this.a;
            if (vr9Var.D()) {
                i2 = lvb.Wc;
            } else {
                i2 = lvb.Vc;
            }
            textPaint.setColor(lvb.v0(i2, vr9Var.D));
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
