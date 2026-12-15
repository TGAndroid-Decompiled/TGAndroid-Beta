package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.RadialProgress2;
public final class us9 extends vs9 implements gt3, kv7 {
    public final xa7 Z;
    public final TLRPC.Document a0;
    public final RadialProgress2 b0;
    public final m7a c0;
    public final TextPaint d0;
    public final TextPaint e0;
    public final TextPaint f0;
    public StaticLayout g0;
    public StaticLayout h0;
    public StaticLayout i0;
    public String j0;
    public float k0;
    public final int l0;
    public final int m0;
    public final int n0;
    public int o0;
    public int p0;
    public int q0;
    public int r0;
    public boolean s0;
    public final RectF t0;
    public byte u0;
    public int v0;
    public boolean w0;
    public boolean x0;
    public boolean y0;
    public final int z0;

    public us9(zt9 zt9Var, Rect rect, int i, TL_iv.pageBlockAudio pageblockaudio) {
        super(zt9Var, rect, i);
        TLRPC.Document document;
        this.d0 = new TextPaint(1);
        this.e0 = new TextPaint(1);
        this.f0 = new TextPaint(1);
        int M = bm.M(16.0f);
        this.l0 = M;
        int M2 = bm.M(9.0f);
        this.m0 = M2;
        int M3 = bm.M(44.0f);
        this.n0 = M3;
        this.r0 = -1;
        this.t0 = new RectF();
        this.v0 = -1;
        xa7 xa7Var = (xa7) zt9Var.m.get(pageblockaudio);
        this.Z = xa7Var;
        if (xa7Var != null) {
            document = xa7Var.F0();
        } else {
            document = null;
        }
        this.a0 = document;
        this.z0 = it3.q(zt9Var.a).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(null, null);
        this.b0 = radialProgress2;
        radialProgress2.setCircleRadius(bm.M(24.0f));
        radialProgress2.o(M - bm.M(2.0f), M2 - bm.M(2.0f), bm.M(2.0f) + M + M3, bm.M(2.0f) + M2 + M3);
        m7a m7aVar = new m7a(null);
        this.c0 = m7aVar;
        m7aVar.h = new qn9(this, (byte) 6);
        n0();
        o0(false);
    }

    @Override
    public final void C(boolean z) {
        o0(true);
    }

    @Override
    public final int K() {
        return L();
    }

    @Override
    public final void O(String str) {
        this.b0.n(true, 1.0f);
        o0(true);
    }

    @Override
    public final boolean R() {
        return this.c0.e;
    }

    @Override
    public final void U() {
        float f;
        View view = this.Y;
        if (view != null) {
            this.b0.l(view);
            this.c0.s = this.Y;
        }
        if (MediaController.y().H(this.Z)) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.k0 = f;
        o0(false);
        zt9 zt9Var = this.a;
        int i = zt9Var.a;
        int i2 = zt9Var.a;
        ov7.f(i).b(this, ov7.j2);
        ov7.f(i2).b(this, ov7.h2);
        ov7.f(i2).b(this, ov7.i2);
        ov7.f(i2).b(this, ov7.g2);
    }

    @Override
    public final void W() {
        zt9 zt9Var = this.a;
        it3.q(zt9Var.a).v(this);
        int i = zt9Var.a;
        ov7.f(i).n(this, ov7.j2);
        ov7.f(i).n(this, ov7.h2);
        ov7.f(i).n(this, ov7.i2);
        ov7.f(i).n(this, ov7.g2);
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
        int i11;
        Drawable drawable;
        int i12;
        int i13;
        int i14;
        xa7 xa7Var = this.Z;
        if (xa7Var != null && this.a0 != null) {
            int i15 = this.r0;
            int i16 = this.c;
            zt9 zt9Var = this.a;
            if (i15 != i16 + zt9Var.S + zt9Var.T || this.s0 != j0()) {
                n0();
            }
            canvas.save();
            canvas.translate(-zt9Var.S, 0.0f);
            if (zt9Var.D()) {
                i = vxb.yc;
            } else {
                i = vxb.Te;
            }
            if (zt9Var.D()) {
                i2 = vxb.zc;
            } else {
                i2 = vxb.Ue;
            }
            if (zt9Var.D()) {
                i3 = vxb.Ab;
            } else {
                i3 = vxb.fd;
            }
            if (zt9Var.D()) {
                i4 = vxb.Bb;
            } else {
                i4 = vxb.gd;
            }
            RadialProgress2 radialProgress2 = this.b0;
            radialProgress2.f(i, i2, i3, i4);
            if (zt9Var.D()) {
                i5 = vxb.oc;
            } else {
                i5 = vxb.me;
            }
            radialProgress2.d = vxb.u0(i5, zt9Var.D);
            if (zt9Var.D()) {
                i6 = vxb.yc;
            } else {
                i6 = vxb.Te;
            }
            radialProgress2.k(vxb.u0(i6, zt9Var.D));
            radialProgress2.draw(canvas);
            boolean H = MediaController.y().H(xa7Var);
            float f = this.k0;
            if (H) {
                if (f != 1.0f) {
                    this.k0 = Math.min(1.0f, f + 0.16f);
                    View view = this.Y;
                    if (view != null) {
                        view.invalidate();
                    }
                }
            } else if (f != 0.0f) {
                this.k0 = Math.max(0.0f, f - 0.16f);
                View view2 = this.Y;
                if (view2 != null) {
                    view2.invalidate();
                }
            }
            if (zt9Var.D()) {
                i7 = vxb.hc;
            } else {
                i7 = vxb.fe;
            }
            int u0 = vxb.u0(i7, zt9Var.D);
            if (zt9Var.D()) {
                i8 = vxb.ic;
            } else {
                i8 = vxb.ge;
            }
            int u02 = vxb.u0(i8, zt9Var.D);
            if (zt9Var.D()) {
                i9 = vxb.kc;
            } else {
                i9 = vxb.ie;
            }
            int u03 = vxb.u0(i9, zt9Var.D);
            if (zt9Var.D()) {
                i10 = vxb.kc;
            } else {
                i10 = vxb.ie;
            }
            int u04 = vxb.u0(i10, zt9Var.D);
            if (zt9Var.D()) {
                i11 = vxb.jc;
            } else {
                i11 = vxb.he;
            }
            int u05 = vxb.u0(i11, zt9Var.D);
            m7a m7aVar = this.c0;
            m7aVar.f(u0, u02, u03, u04, u05);
            float f2 = this.k0;
            int i17 = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
            int i18 = this.l0;
            if (i17 > 0) {
                if (f2 != 1.0f) {
                    int i19 = this.o0;
                    canvas.saveLayerAlpha(i19, this.p0, bm.M(24.0f) + i19 + this.q0, bm.M(30.0f) + this.p0, (int) (this.k0 * 255.0f), 31);
                } else {
                    canvas.save();
                }
                canvas.translate(this.o0, this.p0);
                m7aVar.b(canvas);
                canvas.restore();
                if (this.i0 != null) {
                    if (zt9Var.D()) {
                        i14 = vxb.fc;
                    } else {
                        i14 = vxb.de;
                    }
                    int u06 = vxb.u0(i14, zt9Var.D);
                    TextPaint textPaint = this.d0;
                    textPaint.setColor(u06);
                    textPaint.setAlpha((int) (textPaint.getAlpha() * this.k0));
                    canvas.save();
                    canvas.translate(bm.M(54.0f) + i18, bm.M(6.0f) + this.p0);
                    this.i0.draw(canvas);
                    canvas.restore();
                }
            }
            if (this.k0 < 1.0f && this.h0 != null) {
                if (zt9Var.D()) {
                    i13 = vxb.fc;
                } else {
                    i13 = vxb.de;
                }
                int u07 = vxb.u0(i13, zt9Var.D);
                TextPaint textPaint2 = this.f0;
                textPaint2.setColor(u07);
                textPaint2.setAlpha((int) ((1.0f - this.k0) * textPaint2.getAlpha()));
                canvas.save();
                canvas.translate(bm.M(54.0f) + i18, bm.M(6.0f) + this.p0);
                this.h0.draw(canvas);
                canvas.restore();
            }
            if (this.g0 != null) {
                if (zt9Var.D()) {
                    i12 = vxb.ec;
                } else {
                    i12 = vxb.ce;
                }
                this.e0.setColor(vxb.u0(i12, zt9Var.D));
                canvas.save();
                canvas.translate(bm.M(54.0f) + i18, this.p0 - bm.M(16.0f));
                this.g0.draw(canvas);
                canvas.restore();
            }
            boolean z = this.s0;
            RectF rectF = this.t0;
            if (z) {
                if (zt9Var.D()) {
                    rxb rxbVar = zt9Var.D;
                    if (rxbVar != null) {
                        drawable = rxbVar.getDrawable("drawableMsgOutMenu");
                    } else {
                        drawable = null;
                    }
                    if (drawable == null) {
                        drawable = vxb.P0("drawableMsgOutMenu");
                    }
                } else {
                    drawable = vxb.W3;
                }
                int M = (this.r0 + this.b.right) - bm.M(32.0f);
                int M2 = bm.M(7.0f);
                drawable.setBounds(M, M2, drawable.getIntrinsicWidth() + M, drawable.getIntrinsicHeight() + M2);
                drawable.draw(canvas);
                rectF.set(M - bm.M(8.0f), 0.0f, bm.M(8.0f) + drawable.getIntrinsicWidth() + M, bm.M(54.0f));
            } else {
                rectF.setEmpty();
            }
            canvas.restore();
        }
    }

    @Override
    public final boolean Z(android.view.MotionEvent r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.us9.Z(android.view.MotionEvent):boolean");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        xa7 xa7Var;
        xa7 xa7Var2 = this.Z;
        if (xa7Var2 != null) {
            if (i == ov7.j2) {
                o0(true);
            } else if (i != ov7.h2 && i != ov7.i2) {
                if (i == ov7.g2 && xa7Var2.f1() == ((Integer) objArr[0]).intValue() && (xa7Var = MediaController.y().v0) != null) {
                    xa7Var2.b0 = xa7Var.b0;
                    xa7Var2.i0 = xa7Var.i0;
                    xa7Var2.j0 = xa7Var.j0;
                    p0();
                }
            } else {
                o0(true);
            }
        }
    }

    @Override
    public final int getObserverTag() {
        return this.z0;
    }

    @Override
    public final void i(long j, long j2) {
        float f;
        if (j2 <= 0) {
            f = 0.0f;
        } else {
            f = ((float) j) / ((float) j2);
        }
        this.b0.n(true, Math.min(1.0f, f));
        int i = this.v0;
        if (i >= 0) {
            if (i == 1) {
                return;
            }
        } else if (this.u0 == 3) {
            return;
        }
        o0(true);
    }

    public final boolean j0() {
        zt9 zt9Var;
        yd2 yd2Var;
        sd2 sd2Var;
        if (this.a0 != null && (yd2Var = (zt9Var = this.a).E) != null && (sd2Var = zt9Var.F) != null && sd2Var.k2(yd2Var)) {
            return true;
        }
        return false;
    }

    public final boolean k0() {
        xa7 xa7Var;
        if (doa.w0 && (xa7Var = this.Z) != null && xa7Var.K3() && !xa7.V5(xa7Var.k) && !ri3.B(xa7.B0(xa7Var.k))) {
            return true;
        }
        return false;
    }

    public final int l0() {
        TLRPC.Document document = this.a0;
        if (document == null) {
            return 0;
        }
        for (int i = 0; i < document.attributes.size(); i++) {
            TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
            if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                return (int) documentAttribute.duration;
            }
        }
        return 0;
    }

    public final int m0() {
        byte b = this.u0;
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

    public final void n0() {
        float f;
        String str;
        String str2;
        String str3;
        char c;
        char c2;
        zt9 zt9Var = this.a;
        this.r0 = this.c + zt9Var.S + zt9Var.T;
        this.s0 = j0();
        int M = bm.M(50.0f) + this.l0;
        int i = this.n0;
        int i2 = M + i;
        this.o0 = i2;
        int i3 = this.r0 - i2;
        if (this.s0) {
            f = 42.0f;
        } else {
            f = 18.0f;
        }
        this.q0 = o40.d(f, i3, 0);
        xa7 xa7Var = this.Z;
        if (xa7Var != null) {
            str = xa7Var.x1(false);
        } else {
            str = null;
        }
        if (xa7Var != null) {
            str2 = xa7Var.z1(false);
        } else {
            str2 = null;
        }
        if (TextUtils.isEmpty(str2)) {
            str3 = null;
        } else {
            String str4 = str;
            str = str2;
            str3 = str4;
        }
        int M2 = bm.M(50.0f) + this.q0;
        boolean isEmpty = TextUtils.isEmpty(str);
        int i4 = this.m0;
        if (!isEmpty) {
            TextPaint textPaint = this.e0;
            textPaint.setTextSize(bm.M(16.0f));
            textPaint.setTypeface(bm.o());
            c2 = '\n';
            c = ' ';
            this.g0 = new StaticLayout(TextUtils.ellipsize(str.replace('\n', ' '), textPaint, M2, TextUtils.TruncateAt.END), this.e0, M2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.p0 = bm.M(11.0f) + ((i - bm.M(30.0f)) / 2) + i4;
        } else {
            c = ' ';
            c2 = '\n';
            this.g0 = null;
            this.p0 = ((i - bm.M(30.0f)) / 2) + i4;
        }
        String h0 = bm.h0(l0(), false, false);
        if (!TextUtils.isEmpty(str3)) {
            StringBuilder m = o40.m(h0, " · ");
            m.append(str3.replace(c2, c));
            h0 = m.toString();
        }
        TextPaint textPaint2 = this.f0;
        textPaint2.setTextSize(bm.M(16.0f));
        this.h0 = new StaticLayout(TextUtils.ellipsize(h0, textPaint2, M2, TextUtils.TruncateAt.END), this.f0, M2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.c0.h(this.q0, bm.M(30.0f));
    }

    public final void o0(boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.us9.o0(boolean):void");
    }

    public final void p0() {
        xa7 xa7Var;
        int l0;
        if (this.a0 != null && (xa7Var = this.Z) != null) {
            m7a m7aVar = this.c0;
            if (!m7aVar.e) {
                m7aVar.g(xa7Var.b0);
            }
            if (MediaController.y().H(xa7Var)) {
                l0 = xa7Var.i0;
            } else {
                l0 = l0();
            }
            String h0 = bm.h0(l0, false, false);
            String str = this.j0;
            if (str == null || !str.equals(h0)) {
                this.j0 = h0;
                TextPaint textPaint = this.d0;
                textPaint.setTextSize(bm.M(16.0f));
                this.i0 = new StaticLayout(h0, textPaint, (int) Math.ceil(textPaint.measureText(h0)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            }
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
