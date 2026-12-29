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
public final class st9 extends tt9 implements zt3, ax7 {
    public boolean A0;
    public boolean B0;
    public final int C0;
    public final dc7 c0;
    public final TLRPC.Document d0;
    public final RadialProgress2 e0;
    public final s8a f0;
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

    public st9(xu9 xu9Var, Rect rect, int i, TL_iv.pageBlockAudio pageblockaudio) {
        super(xu9Var, rect, i);
        TLRPC.Document document;
        this.g0 = new TextPaint(1);
        this.h0 = new TextPaint(1);
        this.i0 = new TextPaint(1);
        int M = nm.M(16.0f);
        this.o0 = M;
        int M2 = nm.M(9.0f);
        this.p0 = M2;
        int M3 = nm.M(44.0f);
        this.q0 = M3;
        this.u0 = -1;
        this.w0 = new RectF();
        this.y0 = -1;
        dc7 dc7Var = (dc7) xu9Var.m.get(pageblockaudio);
        this.c0 = dc7Var;
        if (dc7Var != null) {
            document = dc7Var.I0();
        } else {
            document = null;
        }
        this.d0 = document;
        this.C0 = bu3.q(xu9Var.a).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(null, null);
        this.e0 = radialProgress2;
        radialProgress2.setCircleRadius(nm.M(24.0f));
        radialProgress2.o(M - nm.M(2.0f), M2 - nm.M(2.0f), nm.M(2.0f) + M + M3, nm.M(2.0f) + M2 + M3);
        s8a s8aVar = new s8a(null);
        this.f0 = s8aVar;
        s8aVar.h = new o79(this, (byte) 14);
        n0();
        o0(false);
    }

    @Override
    public final void H(boolean z) {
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
    public final void T(String str) {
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
        xu9 xu9Var = this.a;
        int i = xu9Var.a;
        int i2 = xu9Var.a;
        ex7.f(i).b(this, ex7.j2);
        ex7.f(i2).b(this, ex7.h2);
        ex7.f(i2).b(this, ex7.i2);
        ex7.f(i2).b(this, ex7.g2);
    }

    @Override
    public final void W() {
        xu9 xu9Var = this.a;
        bu3.q(xu9Var.a).v(this);
        int i = xu9Var.a;
        ex7.f(i).n(this, ex7.j2);
        ex7.f(i).n(this, ex7.h2);
        ex7.f(i).n(this, ex7.i2);
        ex7.f(i).n(this, ex7.g2);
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
        dc7 dc7Var = this.c0;
        if (dc7Var != null && this.d0 != null) {
            int i15 = this.u0;
            int i16 = this.c;
            xu9 xu9Var = this.a;
            if (i15 != i16 + xu9Var.S + xu9Var.T || this.v0 != j0()) {
                n0();
            }
            canvas.save();
            canvas.translate(-xu9Var.S, 0.0f);
            if (xu9Var.D()) {
                i = yle.yc;
            } else {
                i = yle.Te;
            }
            if (xu9Var.D()) {
                i2 = yle.zc;
            } else {
                i2 = yle.Ue;
            }
            if (xu9Var.D()) {
                i3 = yle.Ab;
            } else {
                i3 = yle.fd;
            }
            if (xu9Var.D()) {
                i4 = yle.Bb;
            } else {
                i4 = yle.gd;
            }
            RadialProgress2 radialProgress2 = this.e0;
            radialProgress2.f(i, i2, i3, i4);
            if (xu9Var.D()) {
                i5 = yle.oc;
            } else {
                i5 = yle.me;
            }
            radialProgress2.d = yle.u0(i5, xu9Var.D);
            if (xu9Var.D()) {
                i6 = yle.yc;
            } else {
                i6 = yle.Te;
            }
            radialProgress2.k(yle.u0(i6, xu9Var.D));
            radialProgress2.draw(canvas);
            boolean H = MediaController.x().H(dc7Var);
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
            if (xu9Var.D()) {
                i7 = yle.hc;
            } else {
                i7 = yle.fe;
            }
            int u0 = yle.u0(i7, xu9Var.D);
            if (xu9Var.D()) {
                i8 = yle.ic;
            } else {
                i8 = yle.ge;
            }
            int u02 = yle.u0(i8, xu9Var.D);
            if (xu9Var.D()) {
                i9 = yle.kc;
            } else {
                i9 = yle.ie;
            }
            int u03 = yle.u0(i9, xu9Var.D);
            if (xu9Var.D()) {
                i10 = yle.kc;
            } else {
                i10 = yle.ie;
            }
            int u04 = yle.u0(i10, xu9Var.D);
            if (xu9Var.D()) {
                i11 = yle.jc;
            } else {
                i11 = yle.he;
            }
            int u05 = yle.u0(i11, xu9Var.D);
            s8a s8aVar = this.f0;
            s8aVar.f(u0, u02, u03, u04, u05);
            float f2 = this.n0;
            int i17 = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
            int i18 = this.o0;
            if (i17 > 0) {
                if (f2 != 1.0f) {
                    int i19 = this.r0;
                    canvas.saveLayerAlpha(i19, this.s0, nm.M(24.0f) + i19 + this.t0, nm.M(30.0f) + this.s0, (int) (this.n0 * 255.0f), 31);
                } else {
                    canvas.save();
                }
                canvas.translate(this.r0, this.s0);
                s8aVar.b(canvas);
                canvas.restore();
                if (this.l0 != null) {
                    if (xu9Var.D()) {
                        i14 = yle.fc;
                    } else {
                        i14 = yle.de;
                    }
                    int u06 = yle.u0(i14, xu9Var.D);
                    TextPaint textPaint = this.g0;
                    textPaint.setColor(u06);
                    textPaint.setAlpha((int) (textPaint.getAlpha() * this.n0));
                    canvas.save();
                    canvas.translate(nm.M(54.0f) + i18, nm.M(6.0f) + this.s0);
                    this.l0.draw(canvas);
                    canvas.restore();
                }
            }
            if (this.n0 < 1.0f && this.k0 != null) {
                if (xu9Var.D()) {
                    i13 = yle.fc;
                } else {
                    i13 = yle.de;
                }
                int u07 = yle.u0(i13, xu9Var.D);
                TextPaint textPaint2 = this.i0;
                textPaint2.setColor(u07);
                textPaint2.setAlpha((int) ((1.0f - this.n0) * textPaint2.getAlpha()));
                canvas.save();
                canvas.translate(nm.M(54.0f) + i18, nm.M(6.0f) + this.s0);
                this.k0.draw(canvas);
                canvas.restore();
            }
            if (this.j0 != null) {
                if (xu9Var.D()) {
                    i12 = yle.ec;
                } else {
                    i12 = yle.ce;
                }
                this.h0.setColor(yle.u0(i12, xu9Var.D));
                canvas.save();
                canvas.translate(nm.M(54.0f) + i18, this.s0 - nm.M(16.0f));
                this.j0.draw(canvas);
                canvas.restore();
            }
            boolean z = this.v0;
            RectF rectF = this.w0;
            if (z) {
                if (xu9Var.D()) {
                    ule uleVar = xu9Var.D;
                    if (uleVar != null) {
                        drawable = uleVar.getDrawable("drawableMsgOutMenu");
                    } else {
                        drawable = null;
                    }
                    if (drawable == null) {
                        drawable = yle.R0("drawableMsgOutMenu");
                    }
                } else {
                    drawable = yle.W3;
                }
                int M = (this.u0 + this.b.right) - nm.M(32.0f);
                int M2 = nm.M(7.0f);
                drawable.setBounds(M, M2, drawable.getIntrinsicWidth() + M, drawable.getIntrinsicHeight() + M2);
                drawable.draw(canvas);
                rectF.set(M - nm.M(8.0f), 0.0f, nm.M(8.0f) + drawable.getIntrinsicWidth() + M, nm.M(54.0f));
            } else {
                rectF.setEmpty();
            }
            canvas.restore();
        }
    }

    @Override
    public final boolean Z(android.view.MotionEvent r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.st9.Z(android.view.MotionEvent):boolean");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        dc7 dc7Var;
        dc7 dc7Var2 = this.c0;
        if (dc7Var2 != null) {
            if (i == ex7.j2) {
                o0(true);
            } else if (i != ex7.h2 && i != ex7.i2) {
                if (i == ex7.g2 && dc7Var2.j1() == ((Integer) objArr[0]).intValue() && (dc7Var = MediaController.x().y0) != null) {
                    dc7Var2.b0 = dc7Var.b0;
                    dc7Var2.i0 = dc7Var.i0;
                    dc7Var2.j0 = dc7Var.j0;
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
    public final void j(long j, long j2) {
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
        xu9 xu9Var;
        pd2 pd2Var;
        id2 id2Var;
        if (this.d0 != null && (pd2Var = (xu9Var = this.a).E) != null && (id2Var = xu9Var.F) != null && id2Var.Z1(pd2Var)) {
            return true;
        }
        return false;
    }

    public final boolean k0() {
        dc7 dc7Var;
        if (apa.v0 && (dc7Var = this.c0) != null && dc7Var.W3() && !dc7.h6(dc7Var.k) && !gj3.B(dc7.E0(dc7Var.k))) {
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
            u0c u0cVar = document.attributes.get(i);
            if (u0cVar instanceof TLRPC.TL_documentAttributeAudio) {
                return (int) u0cVar.duration;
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
        xu9 xu9Var = this.a;
        this.u0 = this.c + xu9Var.S + xu9Var.T;
        this.v0 = j0();
        int M = nm.M(50.0f) + this.o0;
        int i = this.q0;
        int i2 = M + i;
        this.r0 = i2;
        int i3 = this.u0 - i2;
        if (this.v0) {
            f = 42.0f;
        } else {
            f = 18.0f;
        }
        this.t0 = h50.d(f, i3, 0);
        dc7 dc7Var = this.c0;
        if (dc7Var != null) {
            str = dc7Var.B1(false);
        } else {
            str = null;
        }
        if (dc7Var != null) {
            str2 = dc7Var.D1(false);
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
        int M2 = nm.M(50.0f) + this.t0;
        boolean isEmpty = TextUtils.isEmpty(str);
        int i4 = this.p0;
        if (!isEmpty) {
            TextPaint textPaint = this.h0;
            textPaint.setTextSize(nm.M(16.0f));
            textPaint.setTypeface(nm.o());
            c2 = '\n';
            c = ' ';
            this.j0 = new StaticLayout(TextUtils.ellipsize(str.replace('\n', ' '), textPaint, M2, TextUtils.TruncateAt.END), this.h0, M2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.s0 = nm.M(11.0f) + ((i - nm.M(30.0f)) / 2) + i4;
        } else {
            c = ' ';
            c2 = '\n';
            this.j0 = null;
            this.s0 = ((i - nm.M(30.0f)) / 2) + i4;
        }
        String h0 = nm.h0(l0(), false, false);
        if (!TextUtils.isEmpty(str3)) {
            StringBuilder l = h50.l(h0, " · ");
            l.append(str3.replace(c2, c));
            h0 = l.toString();
        }
        TextPaint textPaint2 = this.i0;
        textPaint2.setTextSize(nm.M(16.0f));
        this.k0 = new StaticLayout(TextUtils.ellipsize(h0, textPaint2, M2, TextUtils.TruncateAt.END), this.i0, M2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.f0.h(this.t0, nm.M(30.0f));
    }

    public final void o0(boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.st9.o0(boolean):void");
    }

    public final void p0() {
        dc7 dc7Var;
        int l0;
        if (this.d0 != null && (dc7Var = this.c0) != null) {
            s8a s8aVar = this.f0;
            if (!s8aVar.e) {
                s8aVar.g(dc7Var.b0);
            }
            if (MediaController.x().H(dc7Var)) {
                l0 = dc7Var.i0;
            } else {
                l0 = l0();
            }
            String h0 = nm.h0(l0, false, false);
            String str = this.m0;
            if (str == null || !str.equals(h0)) {
                this.m0 = h0;
                TextPaint textPaint = this.g0;
                textPaint.setTextSize(nm.M(16.0f));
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
