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
import org.telegram.ui.Components.RadialProgress2;
public final class ao9 extends bo9 implements js3, ss7 {
    public boolean A0;
    public boolean B0;
    public final int C0;
    public final z77 c0;
    public final TLRPC.Document d0;
    public final RadialProgress2 e0;
    public final r2a f0;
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

    public ao9(fp9 fp9Var, Rect rect, int i, zjc zjcVar) {
        super(fp9Var, rect, i);
        TLRPC.Document document;
        this.g0 = new TextPaint(1);
        this.h0 = new TextPaint(1);
        this.i0 = new TextPaint(1);
        int M = pm.M(16.0f);
        this.o0 = M;
        int M2 = pm.M(9.0f);
        this.p0 = M2;
        int M3 = pm.M(44.0f);
        this.q0 = M3;
        this.u0 = -1;
        this.w0 = new RectF();
        this.y0 = -1;
        z77 z77Var = (z77) fp9Var.m.get(zjcVar);
        this.c0 = z77Var;
        if (z77Var != null) {
            document = z77Var.I0();
        } else {
            document = null;
        }
        this.d0 = document;
        this.C0 = ls3.q(fp9Var.a).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(null, null);
        this.e0 = radialProgress2;
        radialProgress2.setCircleRadius(pm.M(24.0f));
        radialProgress2.o(M - pm.M(2.0f), M2 - pm.M(2.0f), pm.M(2.0f) + M + M3, pm.M(2.0f) + M2 + M3);
        r2a r2aVar = new r2a(null);
        this.f0 = r2aVar;
        r2aVar.h = new s09(this, (byte) 16);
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
        fp9 fp9Var = this.a;
        int i = fp9Var.a;
        int i2 = fp9Var.a;
        ws7.f(i).b(this, ws7.j2);
        ws7.f(i2).b(this, ws7.h2);
        ws7.f(i2).b(this, ws7.i2);
        ws7.f(i2).b(this, ws7.g2);
    }

    @Override
    public final void W() {
        fp9 fp9Var = this.a;
        ls3.q(fp9Var.a).v(this);
        int i = fp9Var.a;
        ws7.f(i).n(this, ws7.j2);
        ws7.f(i).n(this, ws7.h2);
        ws7.f(i).n(this, ws7.i2);
        ws7.f(i).n(this, ws7.g2);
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
        z77 z77Var = this.c0;
        if (z77Var != null && this.d0 != null) {
            int i15 = this.u0;
            int i16 = this.c;
            fp9 fp9Var = this.a;
            if (i15 != i16 + fp9Var.S + fp9Var.T || this.v0 != j0()) {
                n0();
            }
            canvas.save();
            canvas.translate(-fp9Var.S, 0.0f);
            if (fp9Var.D()) {
                i = ave.yc;
            } else {
                i = ave.Te;
            }
            if (fp9Var.D()) {
                i2 = ave.zc;
            } else {
                i2 = ave.Ue;
            }
            if (fp9Var.D()) {
                i3 = ave.Ab;
            } else {
                i3 = ave.fd;
            }
            if (fp9Var.D()) {
                i4 = ave.Bb;
            } else {
                i4 = ave.gd;
            }
            RadialProgress2 radialProgress2 = this.e0;
            radialProgress2.f(i, i2, i3, i4);
            if (fp9Var.D()) {
                i5 = ave.oc;
            } else {
                i5 = ave.me;
            }
            radialProgress2.d = ave.u0(i5, fp9Var.D);
            if (fp9Var.D()) {
                i6 = ave.yc;
            } else {
                i6 = ave.Te;
            }
            radialProgress2.k(ave.u0(i6, fp9Var.D));
            radialProgress2.draw(canvas);
            boolean H = MediaController.x().H(z77Var);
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
            if (fp9Var.D()) {
                i7 = ave.hc;
            } else {
                i7 = ave.fe;
            }
            int u0 = ave.u0(i7, fp9Var.D);
            if (fp9Var.D()) {
                i8 = ave.ic;
            } else {
                i8 = ave.ge;
            }
            int u02 = ave.u0(i8, fp9Var.D);
            if (fp9Var.D()) {
                i9 = ave.kc;
            } else {
                i9 = ave.ie;
            }
            int u03 = ave.u0(i9, fp9Var.D);
            if (fp9Var.D()) {
                i10 = ave.kc;
            } else {
                i10 = ave.ie;
            }
            int u04 = ave.u0(i10, fp9Var.D);
            if (fp9Var.D()) {
                i11 = ave.jc;
            } else {
                i11 = ave.he;
            }
            int u05 = ave.u0(i11, fp9Var.D);
            r2a r2aVar = this.f0;
            r2aVar.f(u0, u02, u03, u04, u05);
            float f2 = this.n0;
            int i17 = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
            int i18 = this.o0;
            if (i17 > 0) {
                if (f2 != 1.0f) {
                    int i19 = this.r0;
                    canvas.saveLayerAlpha(i19, this.s0, pm.M(24.0f) + i19 + this.t0, pm.M(30.0f) + this.s0, (int) (this.n0 * 255.0f), 31);
                } else {
                    canvas.save();
                }
                canvas.translate(this.r0, this.s0);
                r2aVar.b(canvas);
                canvas.restore();
                if (this.l0 != null) {
                    if (fp9Var.D()) {
                        i14 = ave.fc;
                    } else {
                        i14 = ave.de;
                    }
                    int u06 = ave.u0(i14, fp9Var.D);
                    TextPaint textPaint = this.g0;
                    textPaint.setColor(u06);
                    textPaint.setAlpha((int) (textPaint.getAlpha() * this.n0));
                    canvas.save();
                    canvas.translate(pm.M(54.0f) + i18, pm.M(6.0f) + this.s0);
                    this.l0.draw(canvas);
                    canvas.restore();
                }
            }
            if (this.n0 < 1.0f && this.k0 != null) {
                if (fp9Var.D()) {
                    i13 = ave.fc;
                } else {
                    i13 = ave.de;
                }
                int u07 = ave.u0(i13, fp9Var.D);
                TextPaint textPaint2 = this.i0;
                textPaint2.setColor(u07);
                textPaint2.setAlpha((int) ((1.0f - this.n0) * textPaint2.getAlpha()));
                canvas.save();
                canvas.translate(pm.M(54.0f) + i18, pm.M(6.0f) + this.s0);
                this.k0.draw(canvas);
                canvas.restore();
            }
            if (this.j0 != null) {
                if (fp9Var.D()) {
                    i12 = ave.ec;
                } else {
                    i12 = ave.ce;
                }
                this.h0.setColor(ave.u0(i12, fp9Var.D));
                canvas.save();
                canvas.translate(pm.M(54.0f) + i18, this.s0 - pm.M(16.0f));
                this.j0.draw(canvas);
                canvas.restore();
            }
            boolean z = this.v0;
            RectF rectF = this.w0;
            if (z) {
                if (fp9Var.D()) {
                    wue wueVar = fp9Var.D;
                    if (wueVar != null) {
                        drawable = wueVar.getDrawable("drawableMsgOutMenu");
                    } else {
                        drawable = null;
                    }
                    if (drawable == null) {
                        drawable = ave.R0("drawableMsgOutMenu");
                    }
                } else {
                    drawable = ave.W3;
                }
                int M = (this.u0 + this.b.right) - pm.M(32.0f);
                int M2 = pm.M(7.0f);
                drawable.setBounds(M, M2, drawable.getIntrinsicWidth() + M, drawable.getIntrinsicHeight() + M2);
                drawable.draw(canvas);
                rectF.set(M - pm.M(8.0f), 0.0f, pm.M(8.0f) + drawable.getIntrinsicWidth() + M, pm.M(54.0f));
            } else {
                rectF.setEmpty();
            }
            canvas.restore();
        }
    }

    @Override
    public final boolean Z(android.view.MotionEvent r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ao9.Z(android.view.MotionEvent):boolean");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        z77 z77Var;
        z77 z77Var2 = this.c0;
        if (z77Var2 != null) {
            if (i == ws7.j2) {
                o0(true);
            } else if (i != ws7.h2 && i != ws7.i2) {
                if (i == ws7.g2 && z77Var2.j1() == ((Integer) objArr[0]).intValue() && (z77Var = MediaController.x().y0) != null) {
                    z77Var2.b0 = z77Var.b0;
                    z77Var2.i0 = z77Var.i0;
                    z77Var2.j0 = z77Var.j0;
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
        fp9 fp9Var;
        hc2 hc2Var;
        ac2 ac2Var;
        if (this.d0 != null && (hc2Var = (fp9Var = this.a).E) != null && (ac2Var = fp9Var.F) != null && ac2Var.U1(hc2Var)) {
            return true;
        }
        return false;
    }

    public final boolean k0() {
        z77 z77Var;
        if (oia.v0 && (z77Var = this.c0) != null && z77Var.W3() && !z77.h6(z77Var.k) && !nth.B(z77.E0(z77Var.k))) {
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
            jvb jvbVar = document.attributes.get(i);
            if (jvbVar instanceof TLRPC.TL_documentAttributeAudio) {
                return (int) jvbVar.duration;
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
        fp9 fp9Var = this.a;
        this.u0 = this.c + fp9Var.S + fp9Var.T;
        this.v0 = j0();
        int M = pm.M(50.0f) + this.o0;
        int i = this.q0;
        int i2 = M + i;
        this.r0 = i2;
        int i3 = this.u0 - i2;
        if (this.v0) {
            f = 42.0f;
        } else {
            f = 18.0f;
        }
        this.t0 = c50.d(f, i3, 0);
        z77 z77Var = this.c0;
        if (z77Var != null) {
            str = z77Var.B1(false);
        } else {
            str = null;
        }
        if (z77Var != null) {
            str2 = z77Var.D1(false);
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
        int M2 = pm.M(50.0f) + this.t0;
        boolean isEmpty = TextUtils.isEmpty(str);
        int i4 = this.p0;
        if (!isEmpty) {
            TextPaint textPaint = this.h0;
            textPaint.setTextSize(pm.M(16.0f));
            textPaint.setTypeface(pm.o());
            c2 = '\n';
            c = ' ';
            this.j0 = new StaticLayout(TextUtils.ellipsize(str.replace('\n', ' '), textPaint, M2, TextUtils.TruncateAt.END), this.h0, M2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.s0 = pm.M(11.0f) + ((i - pm.M(30.0f)) / 2) + i4;
        } else {
            c = ' ';
            c2 = '\n';
            this.j0 = null;
            this.s0 = ((i - pm.M(30.0f)) / 2) + i4;
        }
        String h0 = pm.h0(l0(), false, false);
        if (!TextUtils.isEmpty(str3)) {
            StringBuilder l = c50.l(h0, " · ");
            l.append(str3.replace(c2, c));
            h0 = l.toString();
        }
        TextPaint textPaint2 = this.i0;
        textPaint2.setTextSize(pm.M(16.0f));
        this.k0 = new StaticLayout(TextUtils.ellipsize(h0, textPaint2, M2, TextUtils.TruncateAt.END), this.i0, M2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.f0.h(this.t0, pm.M(30.0f));
    }

    public final void o0(boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ao9.o0(boolean):void");
    }

    public final void p0() {
        z77 z77Var;
        int l0;
        if (this.d0 != null && (z77Var = this.c0) != null) {
            r2a r2aVar = this.f0;
            if (!r2aVar.e) {
                r2aVar.g(z77Var.b0);
            }
            if (MediaController.x().H(z77Var)) {
                l0 = z77Var.i0;
            } else {
                l0 = l0();
            }
            String h0 = pm.h0(l0, false, false);
            String str = this.m0;
            if (str == null || !str.equals(h0)) {
                this.m0 = h0;
                TextPaint textPaint = this.g0;
                textPaint.setTextSize(pm.M(16.0f));
                this.l0 = new StaticLayout(h0, textPaint, (int) Math.ceil(textPaint.measureText(h0)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            }
            View view = this.b0;
            if (view != null) {
                view.invalidate();
            }
        }
    }

    @Override
    public final void m(long j, long j2) {
    }
}
