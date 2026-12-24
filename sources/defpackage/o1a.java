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
public final class o1a extends p1a implements gx3, f38 {
    public boolean A0;
    public boolean B0;
    public final int C0;
    public final fi7 c0;
    public final TLRPC.Document d0;
    public final RadialProgress2 e0;
    public final zga f0;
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

    public o1a(t2a t2aVar, Rect rect, int i, TL_iv.pageBlockAudio pageblockaudio) {
        super(t2aVar, rect, i);
        TLRPC.Document document;
        this.g0 = new TextPaint(1);
        this.h0 = new TextPaint(1);
        this.i0 = new TextPaint(1);
        int M = cn.M(16.0f);
        this.o0 = M;
        int M2 = cn.M(9.0f);
        this.p0 = M2;
        int M3 = cn.M(44.0f);
        this.q0 = M3;
        this.u0 = -1;
        this.w0 = new RectF();
        this.y0 = -1;
        fi7 fi7Var = (fi7) t2aVar.m.get(pageblockaudio);
        this.c0 = fi7Var;
        if (fi7Var != null) {
            document = fi7Var.I0();
        } else {
            document = null;
        }
        this.d0 = document;
        this.C0 = ix3.q(t2aVar.a).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(null, null);
        this.e0 = radialProgress2;
        radialProgress2.setCircleRadius(cn.M(24.0f));
        radialProgress2.o(M - cn.M(2.0f), M2 - cn.M(2.0f), cn.M(2.0f) + M + M3, cn.M(2.0f) + M2 + M3);
        zga zgaVar = new zga(null);
        this.f0 = zgaVar;
        zgaVar.h = new jk9(this, (byte) 11);
        n0();
        o0(false);
    }

    @Override
    public final void G(boolean z) {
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
        t2a t2aVar = this.a;
        int i = t2aVar.a;
        int i2 = t2aVar.a;
        j38.f(i).b(this, j38.j2);
        j38.f(i2).b(this, j38.h2);
        j38.f(i2).b(this, j38.i2);
        j38.f(i2).b(this, j38.g2);
    }

    @Override
    public final void W() {
        t2a t2aVar = this.a;
        ix3.q(t2aVar.a).v(this);
        int i = t2aVar.a;
        j38.f(i).n(this, j38.j2);
        j38.f(i).n(this, j38.h2);
        j38.f(i).n(this, j38.i2);
        j38.f(i).n(this, j38.g2);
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
        fi7 fi7Var = this.c0;
        if (fi7Var != null && this.d0 != null) {
            int i15 = this.u0;
            int i16 = this.c;
            t2a t2aVar = this.a;
            if (i15 != i16 + t2aVar.S + t2aVar.T || this.v0 != j0()) {
                n0();
            }
            canvas.save();
            canvas.translate(-t2aVar.S, 0.0f);
            if (t2aVar.D()) {
                i = l8c.yc;
            } else {
                i = l8c.Te;
            }
            if (t2aVar.D()) {
                i2 = l8c.zc;
            } else {
                i2 = l8c.Ue;
            }
            if (t2aVar.D()) {
                i3 = l8c.Ab;
            } else {
                i3 = l8c.fd;
            }
            if (t2aVar.D()) {
                i4 = l8c.Bb;
            } else {
                i4 = l8c.gd;
            }
            RadialProgress2 radialProgress2 = this.e0;
            radialProgress2.f(i, i2, i3, i4);
            if (t2aVar.D()) {
                i5 = l8c.oc;
            } else {
                i5 = l8c.me;
            }
            radialProgress2.d = l8c.u0(i5, t2aVar.D);
            if (t2aVar.D()) {
                i6 = l8c.yc;
            } else {
                i6 = l8c.Te;
            }
            radialProgress2.k(l8c.u0(i6, t2aVar.D));
            radialProgress2.draw(canvas);
            boolean H = MediaController.x().H(fi7Var);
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
            if (t2aVar.D()) {
                i7 = l8c.hc;
            } else {
                i7 = l8c.fe;
            }
            int u0 = l8c.u0(i7, t2aVar.D);
            if (t2aVar.D()) {
                i8 = l8c.ic;
            } else {
                i8 = l8c.ge;
            }
            int u02 = l8c.u0(i8, t2aVar.D);
            if (t2aVar.D()) {
                i9 = l8c.kc;
            } else {
                i9 = l8c.ie;
            }
            int u03 = l8c.u0(i9, t2aVar.D);
            if (t2aVar.D()) {
                i10 = l8c.kc;
            } else {
                i10 = l8c.ie;
            }
            int u04 = l8c.u0(i10, t2aVar.D);
            if (t2aVar.D()) {
                i11 = l8c.jc;
            } else {
                i11 = l8c.he;
            }
            int u05 = l8c.u0(i11, t2aVar.D);
            zga zgaVar = this.f0;
            zgaVar.f(u0, u02, u03, u04, u05);
            float f2 = this.n0;
            int i17 = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
            int i18 = this.o0;
            if (i17 > 0) {
                if (f2 != 1.0f) {
                    int i19 = this.r0;
                    canvas.saveLayerAlpha(i19, this.s0, cn.M(24.0f) + i19 + this.t0, cn.M(30.0f) + this.s0, (int) (this.n0 * 255.0f), 31);
                } else {
                    canvas.save();
                }
                canvas.translate(this.r0, this.s0);
                zgaVar.b(canvas);
                canvas.restore();
                if (this.l0 != null) {
                    if (t2aVar.D()) {
                        i14 = l8c.fc;
                    } else {
                        i14 = l8c.de;
                    }
                    int u06 = l8c.u0(i14, t2aVar.D);
                    TextPaint textPaint = this.g0;
                    textPaint.setColor(u06);
                    textPaint.setAlpha((int) (textPaint.getAlpha() * this.n0));
                    canvas.save();
                    canvas.translate(cn.M(54.0f) + i18, cn.M(6.0f) + this.s0);
                    this.l0.draw(canvas);
                    canvas.restore();
                }
            }
            if (this.n0 < 1.0f && this.k0 != null) {
                if (t2aVar.D()) {
                    i13 = l8c.fc;
                } else {
                    i13 = l8c.de;
                }
                int u07 = l8c.u0(i13, t2aVar.D);
                TextPaint textPaint2 = this.i0;
                textPaint2.setColor(u07);
                textPaint2.setAlpha((int) ((1.0f - this.n0) * textPaint2.getAlpha()));
                canvas.save();
                canvas.translate(cn.M(54.0f) + i18, cn.M(6.0f) + this.s0);
                this.k0.draw(canvas);
                canvas.restore();
            }
            if (this.j0 != null) {
                if (t2aVar.D()) {
                    i12 = l8c.ec;
                } else {
                    i12 = l8c.ce;
                }
                this.h0.setColor(l8c.u0(i12, t2aVar.D));
                canvas.save();
                canvas.translate(cn.M(54.0f) + i18, this.s0 - cn.M(16.0f));
                this.j0.draw(canvas);
                canvas.restore();
            }
            boolean z = this.v0;
            RectF rectF = this.w0;
            if (z) {
                if (t2aVar.D()) {
                    h8c h8cVar = t2aVar.D;
                    if (h8cVar != null) {
                        drawable = h8cVar.getDrawable("drawableMsgOutMenu");
                    } else {
                        drawable = null;
                    }
                    if (drawable == null) {
                        drawable = l8c.R0("drawableMsgOutMenu");
                    }
                } else {
                    drawable = l8c.W3;
                }
                int M = (this.u0 + this.b.right) - cn.M(32.0f);
                int M2 = cn.M(7.0f);
                drawable.setBounds(M, M2, drawable.getIntrinsicWidth() + M, drawable.getIntrinsicHeight() + M2);
                drawable.draw(canvas);
                rectF.set(M - cn.M(8.0f), 0.0f, cn.M(8.0f) + drawable.getIntrinsicWidth() + M, cn.M(54.0f));
            } else {
                rectF.setEmpty();
            }
            canvas.restore();
        }
    }

    @Override
    public final boolean Z(android.view.MotionEvent r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o1a.Z(android.view.MotionEvent):boolean");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        fi7 fi7Var;
        fi7 fi7Var2 = this.c0;
        if (fi7Var2 != null) {
            if (i == j38.j2) {
                o0(true);
            } else if (i != j38.h2 && i != j38.i2) {
                if (i == j38.g2 && fi7Var2.i1() == ((Integer) objArr[0]).intValue() && (fi7Var = MediaController.x().y0) != null) {
                    fi7Var2.b0 = fi7Var.b0;
                    fi7Var2.i0 = fi7Var.i0;
                    fi7Var2.j0 = fi7Var.j0;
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
        t2a t2aVar;
        eg2 eg2Var;
        xf2 xf2Var;
        if (this.d0 != null && (eg2Var = (t2aVar = this.a).E) != null && (xf2Var = t2aVar.F) != null && xf2Var.V1(eg2Var)) {
            return true;
        }
        return false;
    }

    public final boolean k0() {
        fi7 fi7Var;
        if (yxa.v0 && (fi7Var = this.c0) != null && fi7Var.U3() && !fi7.f6(fi7Var.k) && !km3.B(fi7.E0(fi7Var.k))) {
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
        t2a t2aVar = this.a;
        this.u0 = this.c + t2aVar.S + t2aVar.T;
        this.v0 = j0();
        int M = cn.M(50.0f) + this.o0;
        int i = this.q0;
        int i2 = M + i;
        this.r0 = i2;
        int i3 = this.u0 - i2;
        if (this.v0) {
            f = 42.0f;
        } else {
            f = 18.0f;
        }
        this.t0 = y50.d(f, i3, 0);
        fi7 fi7Var = this.c0;
        if (fi7Var != null) {
            str = fi7Var.A1(false);
        } else {
            str = null;
        }
        if (fi7Var != null) {
            str2 = fi7Var.C1(false);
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
        int M2 = cn.M(50.0f) + this.t0;
        boolean isEmpty = TextUtils.isEmpty(str);
        int i4 = this.p0;
        if (!isEmpty) {
            TextPaint textPaint = this.h0;
            textPaint.setTextSize(cn.M(16.0f));
            textPaint.setTypeface(cn.o());
            c2 = '\n';
            c = ' ';
            this.j0 = new StaticLayout(TextUtils.ellipsize(str.replace('\n', ' '), textPaint, M2, TextUtils.TruncateAt.END), this.h0, M2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.s0 = cn.M(11.0f) + ((i - cn.M(30.0f)) / 2) + i4;
        } else {
            c = ' ';
            c2 = '\n';
            this.j0 = null;
            this.s0 = ((i - cn.M(30.0f)) / 2) + i4;
        }
        String h0 = cn.h0(l0(), false, false);
        if (!TextUtils.isEmpty(str3)) {
            StringBuilder l = y50.l(h0, " · ");
            l.append(str3.replace(c2, c));
            h0 = l.toString();
        }
        TextPaint textPaint2 = this.i0;
        textPaint2.setTextSize(cn.M(16.0f));
        this.k0 = new StaticLayout(TextUtils.ellipsize(h0, textPaint2, M2, TextUtils.TruncateAt.END), this.i0, M2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.f0.h(this.t0, cn.M(30.0f));
    }

    public final void o0(boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o1a.o0(boolean):void");
    }

    public final void p0() {
        fi7 fi7Var;
        int l0;
        if (this.d0 != null && (fi7Var = this.c0) != null) {
            zga zgaVar = this.f0;
            if (!zgaVar.e) {
                zgaVar.g(fi7Var.b0);
            }
            if (MediaController.x().H(fi7Var)) {
                l0 = fi7Var.i0;
            } else {
                l0 = l0();
            }
            String h0 = cn.h0(l0, false, false);
            String str = this.m0;
            if (str == null || !str.equals(h0)) {
                this.m0 = h0;
                TextPaint textPaint = this.g0;
                textPaint.setTextSize(cn.M(16.0f));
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
