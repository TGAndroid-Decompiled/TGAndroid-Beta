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
public final class h1a extends i1a implements ax3, a38 {
    public boolean A0;
    public boolean B0;
    public final int C0;
    public final vh7 c0;
    public final TLRPC.Document d0;
    public final RadialProgress2 e0;
    public final sga f0;
    public final TextPaint g0;
    public final TextPaint h0;
    public final TextPaint i0;
    public StaticLayout j0;
    public StaticLayout k0;
    public StaticLayout l0;
    public String m0;
    public float n0;
    public final int o0;
    public final int p0;
    public final int q0;
    public int r0;
    public int s0;
    public int t0;
    public int u0;
    public boolean v0;
    public final RectF w0;
    public byte x0;
    public int y0;
    public boolean z0;

    public h1a(m2a m2aVar, Rect rect, int i, TL_iv.pageBlockAudio pageblockaudio) {
        super(m2aVar, rect, i);
        TLRPC.Document document;
        this.g0 = new TextPaint(1);
        this.h0 = new TextPaint(1);
        this.i0 = new TextPaint(1);
        int M = an.M(16.0f);
        this.o0 = M;
        int M2 = an.M(9.0f);
        this.p0 = M2;
        int M3 = an.M(44.0f);
        this.q0 = M3;
        this.u0 = -1;
        this.w0 = new RectF();
        this.y0 = -1;
        vh7 vh7Var = (vh7) m2aVar.m.get(pageblockaudio);
        this.c0 = vh7Var;
        if (vh7Var != null) {
            document = vh7Var.I0();
        } else {
            document = null;
        }
        this.d0 = document;
        this.C0 = cx3.q(m2aVar.a).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(null, null);
        this.e0 = radialProgress2;
        radialProgress2.setCircleRadius(an.M(24.0f));
        radialProgress2.o(M - an.M(2.0f), M2 - an.M(2.0f), an.M(2.0f) + M + M3, an.M(2.0f) + M2 + M3);
        sga sgaVar = new sga(null);
        this.f0 = sgaVar;
        sgaVar.h = new ui9(this, (byte) 12);
        n0();
        o0(false);
    }

    @Override
    public final void F(boolean z) {
        o0(true);
    }

    @Override
    public final int K() {
        return L();
    }

    @Override
    public final boolean Q() {
        return this.f0.e;
    }

    @Override
    public final void S(String str) {
        this.e0.n(true, 1.0f);
        o0(true);
    }

    @Override
    public final void U() {
        float f;
        View view = this.b0;
        if (view != null) {
            this.e0.l(view);
            this.f0.s = this.b0;
        }
        if (MediaController.x().H(this.c0)) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.n0 = f;
        o0(false);
        m2a m2aVar = this.a;
        int i = m2aVar.a;
        int i2 = m2aVar.a;
        e38.f(i).b(this, e38.j2);
        e38.f(i2).b(this, e38.h2);
        e38.f(i2).b(this, e38.i2);
        e38.f(i2).b(this, e38.g2);
    }

    @Override
    public final void W() {
        m2a m2aVar = this.a;
        cx3.q(m2aVar.a).v(this);
        int i = m2aVar.a;
        e38.f(i).n(this, e38.j2);
        e38.f(i).n(this, e38.h2);
        e38.f(i).n(this, e38.i2);
        e38.f(i).n(this, e38.g2);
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
        vh7 vh7Var = this.c0;
        if (vh7Var != null && this.d0 != null) {
            int i15 = this.u0;
            int i16 = this.c;
            m2a m2aVar = this.a;
            if (i15 != i16 + m2aVar.S + m2aVar.T || this.v0 != j0()) {
                n0();
            }
            canvas.save();
            canvas.translate(-m2aVar.S, 0.0f);
            if (m2aVar.D()) {
                i = ord.yc;
            } else {
                i = ord.Te;
            }
            if (m2aVar.D()) {
                i2 = ord.zc;
            } else {
                i2 = ord.Ue;
            }
            if (m2aVar.D()) {
                i3 = ord.Ab;
            } else {
                i3 = ord.fd;
            }
            if (m2aVar.D()) {
                i4 = ord.Bb;
            } else {
                i4 = ord.gd;
            }
            RadialProgress2 radialProgress2 = this.e0;
            radialProgress2.f(i, i2, i3, i4);
            if (m2aVar.D()) {
                i5 = ord.oc;
            } else {
                i5 = ord.me;
            }
            radialProgress2.d = ord.u0(i5, m2aVar.D);
            if (m2aVar.D()) {
                i6 = ord.yc;
            } else {
                i6 = ord.Te;
            }
            radialProgress2.k(ord.u0(i6, m2aVar.D));
            radialProgress2.draw(canvas);
            boolean H = MediaController.x().H(vh7Var);
            float f = this.n0;
            if (H) {
                if (f != 1.0f) {
                    this.n0 = Math.min(1.0f, f + 0.16f);
                    View view = this.b0;
                    if (view != null) {
                        view.invalidate();
                    }
                }
            } else if (f != 0.0f) {
                this.n0 = Math.max(0.0f, f - 0.16f);
                View view2 = this.b0;
                if (view2 != null) {
                    view2.invalidate();
                }
            }
            if (m2aVar.D()) {
                i7 = ord.hc;
            } else {
                i7 = ord.fe;
            }
            int u0 = ord.u0(i7, m2aVar.D);
            if (m2aVar.D()) {
                i8 = ord.ic;
            } else {
                i8 = ord.ge;
            }
            int u02 = ord.u0(i8, m2aVar.D);
            if (m2aVar.D()) {
                i9 = ord.kc;
            } else {
                i9 = ord.ie;
            }
            int u03 = ord.u0(i9, m2aVar.D);
            if (m2aVar.D()) {
                i10 = ord.kc;
            } else {
                i10 = ord.ie;
            }
            int u04 = ord.u0(i10, m2aVar.D);
            if (m2aVar.D()) {
                i11 = ord.jc;
            } else {
                i11 = ord.he;
            }
            int u05 = ord.u0(i11, m2aVar.D);
            sga sgaVar = this.f0;
            sgaVar.f(u0, u02, u03, u04, u05);
            float f2 = this.n0;
            int i17 = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
            int i18 = this.o0;
            if (i17 > 0) {
                if (f2 != 1.0f) {
                    int i19 = this.r0;
                    canvas.saveLayerAlpha(i19, this.s0, an.M(24.0f) + i19 + this.t0, an.M(30.0f) + this.s0, (int) (this.n0 * 255.0f), 31);
                } else {
                    canvas.save();
                }
                canvas.translate(this.r0, this.s0);
                sgaVar.b(canvas);
                canvas.restore();
                if (this.l0 != null) {
                    if (m2aVar.D()) {
                        i14 = ord.fc;
                    } else {
                        i14 = ord.de;
                    }
                    int u06 = ord.u0(i14, m2aVar.D);
                    TextPaint textPaint = this.g0;
                    textPaint.setColor(u06);
                    textPaint.setAlpha((int) (textPaint.getAlpha() * this.n0));
                    canvas.save();
                    canvas.translate(an.M(54.0f) + i18, an.M(6.0f) + this.s0);
                    this.l0.draw(canvas);
                    canvas.restore();
                }
            }
            if (this.n0 < 1.0f && this.k0 != null) {
                if (m2aVar.D()) {
                    i13 = ord.fc;
                } else {
                    i13 = ord.de;
                }
                int u07 = ord.u0(i13, m2aVar.D);
                TextPaint textPaint2 = this.i0;
                textPaint2.setColor(u07);
                textPaint2.setAlpha((int) ((1.0f - this.n0) * textPaint2.getAlpha()));
                canvas.save();
                canvas.translate(an.M(54.0f) + i18, an.M(6.0f) + this.s0);
                this.k0.draw(canvas);
                canvas.restore();
            }
            if (this.j0 != null) {
                if (m2aVar.D()) {
                    i12 = ord.ec;
                } else {
                    i12 = ord.ce;
                }
                this.h0.setColor(ord.u0(i12, m2aVar.D));
                canvas.save();
                canvas.translate(an.M(54.0f) + i18, this.s0 - an.M(16.0f));
                this.j0.draw(canvas);
                canvas.restore();
            }
            boolean z = this.v0;
            RectF rectF = this.w0;
            if (z) {
                if (m2aVar.D()) {
                    krd krdVar = m2aVar.D;
                    if (krdVar != null) {
                        drawable = krdVar.getDrawable("drawableMsgOutMenu");
                    } else {
                        drawable = null;
                    }
                    if (drawable == null) {
                        drawable = ord.R0("drawableMsgOutMenu");
                    }
                } else {
                    drawable = ord.W3;
                }
                int M = (this.u0 + this.b.right) - an.M(32.0f);
                int M2 = an.M(7.0f);
                drawable.setBounds(M, M2, drawable.getIntrinsicWidth() + M, drawable.getIntrinsicHeight() + M2);
                drawable.draw(canvas);
                rectF.set(M - an.M(8.0f), 0.0f, an.M(8.0f) + drawable.getIntrinsicWidth() + M, an.M(54.0f));
            } else {
                rectF.setEmpty();
            }
            canvas.restore();
        }
    }

    @Override
    public final boolean Z(android.view.MotionEvent r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h1a.Z(android.view.MotionEvent):boolean");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        vh7 vh7Var;
        vh7 vh7Var2 = this.c0;
        if (vh7Var2 != null) {
            if (i == e38.j2) {
                o0(true);
            } else if (i != e38.h2 && i != e38.i2) {
                if (i == e38.g2 && vh7Var2.i1() == ((Integer) objArr[0]).intValue() && (vh7Var = MediaController.x().y0) != null) {
                    vh7Var2.b0 = vh7Var.b0;
                    vh7Var2.i0 = vh7Var.i0;
                    vh7Var2.j0 = vh7Var.j0;
                    p0();
                }
            } else {
                o0(true);
            }
        }
    }

    @Override
    public final int getObserverTag() {
        return this.C0;
    }

    @Override
    public final void i(long j, long j2) {
        float f;
        if (j2 <= 0) {
            f = 0.0f;
        } else {
            f = ((float) j) / ((float) j2);
        }
        this.e0.n(true, Math.min(1.0f, f));
        int i = this.y0;
        if (i >= 0) {
            if (i == 1) {
                return;
            }
        } else if (this.x0 == 3) {
            return;
        }
        o0(true);
    }

    public final boolean j0() {
        m2a m2aVar;
        wf2 wf2Var;
        pf2 pf2Var;
        if (this.d0 != null && (wf2Var = (m2aVar = this.a).E) != null && (pf2Var = m2aVar.F) != null && pf2Var.Y1(wf2Var)) {
            return true;
        }
        return false;
    }

    public final boolean k0() {
        vh7 vh7Var;
        if (pxa.v0 && (vh7Var = this.c0) != null && vh7Var.U3() && !vh7.f6(vh7Var.k) && !dm3.B(vh7.E0(vh7Var.k))) {
            return true;
        }
        return false;
    }

    public final int l0() {
        TLRPC.Document document = this.d0;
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
        byte b = this.x0;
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
        m2a m2aVar = this.a;
        this.u0 = this.c + m2aVar.S + m2aVar.T;
        this.v0 = j0();
        int M = an.M(50.0f) + this.o0;
        int i = this.q0;
        int i2 = M + i;
        this.r0 = i2;
        int i3 = this.u0 - i2;
        if (this.v0) {
            f = 42.0f;
        } else {
            f = 18.0f;
        }
        this.t0 = w50.d(f, i3, 0);
        vh7 vh7Var = this.c0;
        if (vh7Var != null) {
            str = vh7Var.A1(false);
        } else {
            str = null;
        }
        if (vh7Var != null) {
            str2 = vh7Var.C1(false);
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
        int M2 = an.M(50.0f) + this.t0;
        boolean isEmpty = TextUtils.isEmpty(str);
        int i4 = this.p0;
        if (!isEmpty) {
            TextPaint textPaint = this.h0;
            textPaint.setTextSize(an.M(16.0f));
            textPaint.setTypeface(an.o());
            c2 = '\n';
            c = ' ';
            this.j0 = new StaticLayout(TextUtils.ellipsize(str.replace('\n', ' '), textPaint, M2, TextUtils.TruncateAt.END), this.h0, M2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.s0 = an.M(11.0f) + ((i - an.M(30.0f)) / 2) + i4;
        } else {
            c = ' ';
            c2 = '\n';
            this.j0 = null;
            this.s0 = ((i - an.M(30.0f)) / 2) + i4;
        }
        String h0 = an.h0(l0(), false, false);
        if (!TextUtils.isEmpty(str3)) {
            StringBuilder l = w50.l(h0, " · ");
            l.append(str3.replace(c2, c));
            h0 = l.toString();
        }
        TextPaint textPaint2 = this.i0;
        textPaint2.setTextSize(an.M(16.0f));
        this.k0 = new StaticLayout(TextUtils.ellipsize(h0, textPaint2, M2, TextUtils.TruncateAt.END), this.i0, M2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.f0.h(this.t0, an.M(30.0f));
    }

    public final void o0(boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h1a.o0(boolean):void");
    }

    public final void p0() {
        vh7 vh7Var;
        int l0;
        if (this.d0 != null && (vh7Var = this.c0) != null) {
            sga sgaVar = this.f0;
            if (!sgaVar.e) {
                sgaVar.g(vh7Var.b0);
            }
            if (MediaController.x().H(vh7Var)) {
                l0 = vh7Var.i0;
            } else {
                l0 = l0();
            }
            String h0 = an.h0(l0, false, false);
            String str = this.m0;
            if (str == null || !str.equals(h0)) {
                this.m0 = h0;
                TextPaint textPaint = this.g0;
                textPaint.setTextSize(an.M(16.0f));
                this.l0 = new StaticLayout(h0, textPaint, (int) Math.ceil(textPaint.measureText(h0)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            }
            View view = this.b0;
            if (view != null) {
                view.invalidate();
            }
        }
    }

    @Override
    public final void n(long j, long j2) {
    }
}
