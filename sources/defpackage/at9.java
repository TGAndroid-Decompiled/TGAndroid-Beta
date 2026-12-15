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
public final class at9 extends bt9 implements jt3, qv7 {
    public final db7 Z;
    public final TLRPC.Document a0;
    public final RadialProgress2 b0;
    public final s7a c0;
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

    public at9(gu9 gu9Var, Rect rect, int i, TL_iv.pageBlockAudio pageblockaudio) {
        super(gu9Var, rect, i);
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
        db7 db7Var = (db7) gu9Var.m.get(pageblockaudio);
        this.Z = db7Var;
        if (db7Var != null) {
            document = db7Var.F0();
        } else {
            document = null;
        }
        this.a0 = document;
        this.z0 = lt3.q(gu9Var.a).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(null, null);
        this.b0 = radialProgress2;
        radialProgress2.setCircleRadius(bm.M(24.0f));
        radialProgress2.o(M - bm.M(2.0f), M2 - bm.M(2.0f), bm.M(2.0f) + M + M3, bm.M(2.0f) + M2 + M3);
        s7a s7aVar = new s7a(null);
        this.c0 = s7aVar;
        s7aVar.h = new wn9(this, (byte) 6);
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
        gu9 gu9Var = this.a;
        int i = gu9Var.a;
        int i2 = gu9Var.a;
        uv7.f(i).b(this, uv7.j2);
        uv7.f(i2).b(this, uv7.h2);
        uv7.f(i2).b(this, uv7.i2);
        uv7.f(i2).b(this, uv7.g2);
    }

    @Override
    public final void W() {
        gu9 gu9Var = this.a;
        lt3.q(gu9Var.a).v(this);
        int i = gu9Var.a;
        uv7.f(i).n(this, uv7.j2);
        uv7.f(i).n(this, uv7.h2);
        uv7.f(i).n(this, uv7.i2);
        uv7.f(i).n(this, uv7.g2);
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
        db7 db7Var = this.Z;
        if (db7Var != null && this.a0 != null) {
            int i15 = this.r0;
            int i16 = this.c;
            gu9 gu9Var = this.a;
            if (i15 != i16 + gu9Var.S + gu9Var.T || this.s0 != j0()) {
                n0();
            }
            canvas.save();
            canvas.translate(-gu9Var.S, 0.0f);
            if (gu9Var.D()) {
                i = gyb.yc;
            } else {
                i = gyb.Te;
            }
            if (gu9Var.D()) {
                i2 = gyb.zc;
            } else {
                i2 = gyb.Ue;
            }
            if (gu9Var.D()) {
                i3 = gyb.Ab;
            } else {
                i3 = gyb.fd;
            }
            if (gu9Var.D()) {
                i4 = gyb.Bb;
            } else {
                i4 = gyb.gd;
            }
            RadialProgress2 radialProgress2 = this.b0;
            radialProgress2.f(i, i2, i3, i4);
            if (gu9Var.D()) {
                i5 = gyb.oc;
            } else {
                i5 = gyb.me;
            }
            radialProgress2.d = gyb.u0(i5, gu9Var.D);
            if (gu9Var.D()) {
                i6 = gyb.yc;
            } else {
                i6 = gyb.Te;
            }
            radialProgress2.k(gyb.u0(i6, gu9Var.D));
            radialProgress2.draw(canvas);
            boolean H = MediaController.y().H(db7Var);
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
            if (gu9Var.D()) {
                i7 = gyb.hc;
            } else {
                i7 = gyb.fe;
            }
            int u0 = gyb.u0(i7, gu9Var.D);
            if (gu9Var.D()) {
                i8 = gyb.ic;
            } else {
                i8 = gyb.ge;
            }
            int u02 = gyb.u0(i8, gu9Var.D);
            if (gu9Var.D()) {
                i9 = gyb.kc;
            } else {
                i9 = gyb.ie;
            }
            int u03 = gyb.u0(i9, gu9Var.D);
            if (gu9Var.D()) {
                i10 = gyb.kc;
            } else {
                i10 = gyb.ie;
            }
            int u04 = gyb.u0(i10, gu9Var.D);
            if (gu9Var.D()) {
                i11 = gyb.jc;
            } else {
                i11 = gyb.he;
            }
            int u05 = gyb.u0(i11, gu9Var.D);
            s7a s7aVar = this.c0;
            s7aVar.f(u0, u02, u03, u04, u05);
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
                s7aVar.b(canvas);
                canvas.restore();
                if (this.i0 != null) {
                    if (gu9Var.D()) {
                        i14 = gyb.fc;
                    } else {
                        i14 = gyb.de;
                    }
                    int u06 = gyb.u0(i14, gu9Var.D);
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
                if (gu9Var.D()) {
                    i13 = gyb.fc;
                } else {
                    i13 = gyb.de;
                }
                int u07 = gyb.u0(i13, gu9Var.D);
                TextPaint textPaint2 = this.f0;
                textPaint2.setColor(u07);
                textPaint2.setAlpha((int) ((1.0f - this.k0) * textPaint2.getAlpha()));
                canvas.save();
                canvas.translate(bm.M(54.0f) + i18, bm.M(6.0f) + this.p0);
                this.h0.draw(canvas);
                canvas.restore();
            }
            if (this.g0 != null) {
                if (gu9Var.D()) {
                    i12 = gyb.ec;
                } else {
                    i12 = gyb.ce;
                }
                this.e0.setColor(gyb.u0(i12, gu9Var.D));
                canvas.save();
                canvas.translate(bm.M(54.0f) + i18, this.p0 - bm.M(16.0f));
                this.g0.draw(canvas);
                canvas.restore();
            }
            boolean z = this.s0;
            RectF rectF = this.t0;
            if (z) {
                if (gu9Var.D()) {
                    cyb cybVar = gu9Var.D;
                    if (cybVar != null) {
                        drawable = cybVar.getDrawable("drawableMsgOutMenu");
                    } else {
                        drawable = null;
                    }
                    if (drawable == null) {
                        drawable = gyb.P0("drawableMsgOutMenu");
                    }
                } else {
                    drawable = gyb.W3;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.at9.Z(android.view.MotionEvent):boolean");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        db7 db7Var;
        db7 db7Var2 = this.Z;
        if (db7Var2 != null) {
            if (i == uv7.j2) {
                o0(true);
            } else if (i != uv7.h2 && i != uv7.i2) {
                if (i == uv7.g2 && db7Var2.f1() == ((Integer) objArr[0]).intValue() && (db7Var = MediaController.y().v0) != null) {
                    db7Var2.b0 = db7Var.b0;
                    db7Var2.i0 = db7Var.i0;
                    db7Var2.j0 = db7Var.j0;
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
        gu9 gu9Var;
        yd2 yd2Var;
        sd2 sd2Var;
        if (this.a0 != null && (yd2Var = (gu9Var = this.a).E) != null && (sd2Var = gu9Var.F) != null && sd2Var.k2(yd2Var)) {
            return true;
        }
        return false;
    }

    public final boolean k0() {
        db7 db7Var;
        if (joa.w0 && (db7Var = this.Z) != null && db7Var.K3() && !db7.V5(db7Var.k) && !si3.B(db7.B0(db7Var.k))) {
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
        gu9 gu9Var = this.a;
        this.r0 = this.c + gu9Var.S + gu9Var.T;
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
        db7 db7Var = this.Z;
        if (db7Var != null) {
            str = db7Var.x1(false);
        } else {
            str = null;
        }
        if (db7Var != null) {
            str2 = db7Var.z1(false);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.at9.o0(boolean):void");
    }

    public final void p0() {
        db7 db7Var;
        int l0;
        if (this.a0 != null && (db7Var = this.Z) != null) {
            s7a s7aVar = this.c0;
            if (!s7aVar.e) {
                s7aVar.g(db7Var.b0);
            }
            if (MediaController.y().H(db7Var)) {
                l0 = db7Var.i0;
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
