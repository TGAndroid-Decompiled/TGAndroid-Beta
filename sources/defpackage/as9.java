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
public final class as9 extends bs9 implements yt3, uv7 {
    public boolean A0;
    public boolean B0;
    public final int C0;
    public final xa7 c0;
    public final TLRPC.Document d0;
    public final RadialProgress2 e0;
    public final x6a f0;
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

    public as9(ft9 ft9Var, Rect rect, int i, TL_iv.pageBlockAudio pageblockaudio) {
        super(ft9Var, rect, i);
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
        xa7 xa7Var = (xa7) ft9Var.m.get(pageblockaudio);
        this.c0 = xa7Var;
        if (xa7Var != null) {
            document = xa7Var.I0();
        } else {
            document = null;
        }
        this.d0 = document;
        this.C0 = au3.q(ft9Var.a).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(null, null);
        this.e0 = radialProgress2;
        radialProgress2.setCircleRadius(nm.M(24.0f));
        radialProgress2.o(M - nm.M(2.0f), M2 - nm.M(2.0f), nm.M(2.0f) + M + M3, nm.M(2.0f) + M2 + M3);
        x6a x6aVar = new x6a(null);
        this.f0 = x6aVar;
        x6aVar.h = new tb9(this, (byte) 10);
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
        ft9 ft9Var = this.a;
        int i = ft9Var.a;
        int i2 = ft9Var.a;
        yv7.f(i).b(this, yv7.j2);
        yv7.f(i2).b(this, yv7.h2);
        yv7.f(i2).b(this, yv7.i2);
        yv7.f(i2).b(this, yv7.g2);
    }

    @Override
    public final void W() {
        ft9 ft9Var = this.a;
        au3.q(ft9Var.a).v(this);
        int i = ft9Var.a;
        yv7.f(i).n(this, yv7.j2);
        yv7.f(i).n(this, yv7.h2);
        yv7.f(i).n(this, yv7.i2);
        yv7.f(i).n(this, yv7.g2);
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
        xa7 xa7Var = this.c0;
        if (xa7Var != null && this.d0 != null) {
            int i15 = this.u0;
            int i16 = this.c;
            ft9 ft9Var = this.a;
            if (i15 != i16 + ft9Var.S + ft9Var.T || this.v0 != j0()) {
                n0();
            }
            canvas.save();
            canvas.translate(-ft9Var.S, 0.0f);
            if (ft9Var.D()) {
                i = aje.yc;
            } else {
                i = aje.Te;
            }
            if (ft9Var.D()) {
                i2 = aje.zc;
            } else {
                i2 = aje.Ue;
            }
            if (ft9Var.D()) {
                i3 = aje.Ab;
            } else {
                i3 = aje.fd;
            }
            if (ft9Var.D()) {
                i4 = aje.Bb;
            } else {
                i4 = aje.gd;
            }
            RadialProgress2 radialProgress2 = this.e0;
            radialProgress2.f(i, i2, i3, i4);
            if (ft9Var.D()) {
                i5 = aje.oc;
            } else {
                i5 = aje.me;
            }
            radialProgress2.d = aje.u0(i5, ft9Var.D);
            if (ft9Var.D()) {
                i6 = aje.yc;
            } else {
                i6 = aje.Te;
            }
            radialProgress2.k(aje.u0(i6, ft9Var.D));
            radialProgress2.draw(canvas);
            boolean H = MediaController.x().H(xa7Var);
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
            if (ft9Var.D()) {
                i7 = aje.hc;
            } else {
                i7 = aje.fe;
            }
            int u0 = aje.u0(i7, ft9Var.D);
            if (ft9Var.D()) {
                i8 = aje.ic;
            } else {
                i8 = aje.ge;
            }
            int u02 = aje.u0(i8, ft9Var.D);
            if (ft9Var.D()) {
                i9 = aje.kc;
            } else {
                i9 = aje.ie;
            }
            int u03 = aje.u0(i9, ft9Var.D);
            if (ft9Var.D()) {
                i10 = aje.kc;
            } else {
                i10 = aje.ie;
            }
            int u04 = aje.u0(i10, ft9Var.D);
            if (ft9Var.D()) {
                i11 = aje.jc;
            } else {
                i11 = aje.he;
            }
            int u05 = aje.u0(i11, ft9Var.D);
            x6a x6aVar = this.f0;
            x6aVar.f(u0, u02, u03, u04, u05);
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
                x6aVar.b(canvas);
                canvas.restore();
                if (this.l0 != null) {
                    if (ft9Var.D()) {
                        i14 = aje.fc;
                    } else {
                        i14 = aje.de;
                    }
                    int u06 = aje.u0(i14, ft9Var.D);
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
                if (ft9Var.D()) {
                    i13 = aje.fc;
                } else {
                    i13 = aje.de;
                }
                int u07 = aje.u0(i13, ft9Var.D);
                TextPaint textPaint2 = this.i0;
                textPaint2.setColor(u07);
                textPaint2.setAlpha((int) ((1.0f - this.n0) * textPaint2.getAlpha()));
                canvas.save();
                canvas.translate(nm.M(54.0f) + i18, nm.M(6.0f) + this.s0);
                this.k0.draw(canvas);
                canvas.restore();
            }
            if (this.j0 != null) {
                if (ft9Var.D()) {
                    i12 = aje.ec;
                } else {
                    i12 = aje.ce;
                }
                this.h0.setColor(aje.u0(i12, ft9Var.D));
                canvas.save();
                canvas.translate(nm.M(54.0f) + i18, this.s0 - nm.M(16.0f));
                this.j0.draw(canvas);
                canvas.restore();
            }
            boolean z = this.v0;
            RectF rectF = this.w0;
            if (z) {
                if (ft9Var.D()) {
                    wie wieVar = ft9Var.D;
                    if (wieVar != null) {
                        drawable = wieVar.getDrawable("drawableMsgOutMenu");
                    } else {
                        drawable = null;
                    }
                    if (drawable == null) {
                        drawable = aje.R0("drawableMsgOutMenu");
                    }
                } else {
                    drawable = aje.W3;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.as9.Z(android.view.MotionEvent):boolean");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        xa7 xa7Var;
        xa7 xa7Var2 = this.c0;
        if (xa7Var2 != null) {
            if (i == yv7.j2) {
                o0(true);
            } else if (i != yv7.h2 && i != yv7.i2) {
                if (i == yv7.g2 && xa7Var2.j1() == ((Integer) objArr[0]).intValue() && (xa7Var = MediaController.x().y0) != null) {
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
        ft9 ft9Var;
        od2 od2Var;
        hd2 hd2Var;
        if (this.d0 != null && (od2Var = (ft9Var = this.a).E) != null && (hd2Var = ft9Var.F) != null && hd2Var.Z1(od2Var)) {
            return true;
        }
        return false;
    }

    public final boolean k0() {
        xa7 xa7Var;
        if (fna.v0 && (xa7Var = this.c0) != null && xa7Var.V3() && !xa7.g6(xa7Var.k) && !fj3.B(xa7.E0(xa7Var.k))) {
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
        ft9 ft9Var = this.a;
        this.u0 = this.c + ft9Var.S + ft9Var.T;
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
        xa7 xa7Var = this.c0;
        if (xa7Var != null) {
            str = xa7Var.B1(false);
        } else {
            str = null;
        }
        if (xa7Var != null) {
            str2 = xa7Var.D1(false);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.as9.o0(boolean):void");
    }

    public final void p0() {
        xa7 xa7Var;
        int l0;
        if (this.d0 != null && (xa7Var = this.c0) != null) {
            x6a x6aVar = this.f0;
            if (!x6aVar.e) {
                x6aVar.g(xa7Var.b0);
            }
            if (MediaController.x().H(xa7Var)) {
                l0 = xa7Var.i0;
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
