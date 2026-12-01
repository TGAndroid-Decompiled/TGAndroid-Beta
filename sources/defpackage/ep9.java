package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import java.io.File;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.RadialProgress2;
public final class ep9 extends vo9 implements rr3 {
    public final TLRPC.Document Z;
    public final RadialProgress2 a0;
    public final ImageReceiver b0;
    public final Paint c0;
    public final TextPaint d0;
    public final TextPaint e0;
    public StaticLayout f0;
    public StaticLayout g0;
    public final int h0;
    public final int i0;
    public final int j0;
    public final int k0;
    public final RectF l0;
    public final boolean m0;
    public byte n0;
    public boolean o0;
    public boolean p0;
    public int q0;
    public final int r0;

    public ep9(zp9 zp9Var, Rect rect, int i, TL_iv.pageBlockDocument pageblockdocument) {
        super(zp9Var, rect, i);
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.b0 = imageReceiver;
        this.c0 = new Paint(1);
        this.d0 = new TextPaint(1);
        this.e0 = new TextPaint(1);
        int M = gl.M(16.0f);
        this.h0 = M;
        int M2 = gl.M(9.0f);
        int M3 = gl.M(42.0f);
        this.j0 = M3;
        this.k0 = gl.M(14.0f);
        this.l0 = new RectF();
        this.q0 = -1;
        TLRPC.Document s = zp9Var.s(pageblockdocument.document_id);
        this.Z = s;
        int M4 = gl.M(10.0f) + zp9Var.S;
        this.i0 = M4;
        boolean W2 = a87.W2(s);
        this.m0 = W2;
        this.r0 = tr3.q(zp9Var.a).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(null, null);
        this.a0 = radialProgress2;
        radialProgress2.setCircleRadius(M3 / 2);
        if (W2) {
            M = ((gl.M(86.0f) - M3) / 2) + M4;
            M2 = gl.M(10.0f) + ((gl.M(86.0f) - M3) / 2);
        }
        radialProgress2.p(M, M2, M + M3, M3 + M2);
        imageReceiver.q0(gl.M(6.0f));
        imageReceiver.A1 = true;
        if (W2) {
            TLRPC.PhotoSize x = vd4.x(s.thumbs, 320, false, null, true);
            imageReceiver.i0(M4, gl.M(10.0f), gl.M(86.0f), gl.M(86.0f));
            imageReceiver.d0(x != null ? jq5.c(x, s) : null, "86_86", iq5.i(s.thumbs), null, zp9Var.b, 1);
        }
        l0();
        m0(false);
    }

    @Override
    public final void B(boolean z) {
        m0(true);
    }

    @Override
    public final int J() {
        float f;
        Rect rect = this.b;
        int i = rect.top;
        if (this.m0) {
            f = 106.0f;
        } else {
            f = 60.0f;
        }
        return gl.M(f) + i + rect.bottom;
    }

    @Override
    public final int K() {
        int i;
        int i2;
        boolean z = this.m0;
        zp9 zp9Var = this.a;
        if (z) {
            i2 = gl.M(86.0f) + (this.i0 - zp9Var.S);
        } else {
            StaticLayout staticLayout = this.g0;
            if (staticLayout != null && staticLayout.getLineCount() > 0) {
                StaticLayout staticLayout2 = this.g0;
                i = (int) Math.ceil(staticLayout2.getLineWidth(staticLayout2.getLineCount() - 1));
            } else {
                i = 0;
            }
            i2 = (this.h0 - zp9Var.S) + this.j0 + this.k0 + i;
        }
        Rect rect = this.b;
        return rect.left + i2 + rect.right;
    }

    @Override
    public final int L() {
        String C;
        String j0;
        int i;
        TLRPC.Document document = this.Z;
        if (document == null) {
            j0 = "";
            C = "";
        } else {
            C = vd4.C(document);
            j0 = gl.j0(document.size, false, false);
        }
        int ceil = (int) Math.ceil(Math.max(this.d0.measureText(C), this.e0.measureText(j0)));
        if (this.m0) {
            i = gl.M(107.0f);
        } else {
            i = this.h0 + this.j0 + this.k0;
        }
        int min = Math.min(this.c, Math.max(gl.M(220.0f), gl.M(48.0f) + i + ceil));
        Rect rect = this.b;
        return rect.left + min + rect.right;
    }

    @Override
    public final void N(String str) {
        this.a0.o(true, 1.0f);
        m0(true);
    }

    @Override
    public final void U() {
        View view = this.Y;
        ImageReceiver imageReceiver = this.b0;
        if (view != null) {
            this.a0.m(view);
            imageReceiver.p0(this.Y);
        }
        imageReceiver.I();
        m0(false);
    }

    @Override
    public final void W() {
        this.b0.K();
        tr3.q(this.a.a).v(this);
    }

    @Override
    public final void X(Canvas canvas) {
        int i;
        int i2;
        int i3;
        yc2 yc2Var;
        sc2 sc2Var;
        int i4;
        TLRPC.Document document = this.Z;
        if (document == null) {
            return;
        }
        if (this.q0 != j0()) {
            l0();
        }
        canvas.save();
        zp9 zp9Var = this.a;
        canvas.translate(-zp9Var.S, 0.0f);
        Drawable drawable = null;
        boolean z = this.m0;
        int i5 = this.i0;
        if (z && !this.b0.h(canvas, null)) {
            if (zp9Var.D()) {
                i4 = ctb.zc;
            } else {
                i4 = ctb.xe;
            }
            int v0 = ctb.v0(i4, zp9Var.D);
            Paint paint = this.c0;
            paint.setColor(v0);
            canvas.drawRoundRect(i5, gl.M(10.0f), gl.M(86.0f) + i5, gl.M(96.0f), gl.M(6.0f), gl.M(6.0f), paint);
        }
        this.a0.draw(canvas);
        if (zp9Var.D()) {
            i = ctb.wc;
        } else {
            i = ctb.ue;
        }
        this.d0.setColor(ctb.v0(i, zp9Var.D));
        if (zp9Var.D()) {
            i2 = ctb.jc;
        } else {
            i2 = ctb.ee;
        }
        this.e0.setColor(ctb.v0(i2, zp9Var.D));
        if (z) {
            i3 = gl.M(97.0f) + i5;
        } else {
            i3 = this.h0 + this.j0 + this.k0;
        }
        int M = gl.M(11.0f);
        int M2 = gl.M(2.0f);
        canvas.save();
        float f = i3;
        canvas.translate(f, M);
        this.f0.draw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate(f, M2 + this.f0.getHeight() + M);
        this.g0.draw(canvas);
        canvas.restore();
        RectF rectF = this.l0;
        if (document != null && (yc2Var = zp9Var.E) != null && (sc2Var = zp9Var.F) != null && sc2Var.Z1(yc2Var)) {
            if (zp9Var.D()) {
                ysb ysbVar = zp9Var.D;
                if (ysbVar != null) {
                    drawable = ysbVar.getDrawable("drawableMsgOutMenu");
                }
                if (drawable == null) {
                    drawable = ctb.P0("drawableMsgOutMenu");
                }
            } else {
                drawable = ctb.c4;
            }
            int M3 = (this.q0 + this.b.right) - gl.M(32.0f);
            int M4 = gl.M(7.0f);
            drawable.setBounds(M3, M4, drawable.getIntrinsicWidth() + M3, drawable.getIntrinsicHeight() + M4);
            drawable.draw(canvas);
            rectF.set(M3 - gl.M(8.0f), 0.0f, gl.M(8.0f) + drawable.getIntrinsicWidth() + M3, gl.M(54.0f));
        } else {
            rectF.setEmpty();
        }
        canvas.restore();
    }

    @Override
    public final boolean Z(android.view.MotionEvent r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ep9.Z(android.view.MotionEvent):boolean");
    }

    @Override
    public final int getObserverTag() {
        return this.r0;
    }

    @Override
    public final void h(long j, long j2) {
        float min;
        if (j2 <= 0) {
            min = 0.0f;
        } else {
            min = Math.min(1.0f, ((float) j) / ((float) j2));
        }
        this.a0.o(true, min);
        if (this.n0 != 2) {
            m0(true);
        }
    }

    public final int j0() {
        zp9 zp9Var = this.a;
        int i = zp9Var.C;
        int i2 = this.c;
        if (i > 0) {
            Rect rect = this.b;
            i2 = Math.min(i2, Math.max(0, (i - rect.left) - rect.right));
        }
        return i2 + zp9Var.S + zp9Var.T;
    }

    public final File k0() {
        TLRPC.Document document = this.Z;
        if (document == null) {
            return null;
        }
        zp9 zp9Var = this.a;
        vd4.H(zp9Var.a);
        File L = vd4.L(document, null, false, true);
        if (L != null && L.exists()) {
            return L;
        }
        vd4.H(zp9Var.a);
        return vd4.L(document, null, true, true);
    }

    public final void l0() {
        int i;
        int i2;
        String C;
        this.q0 = j0();
        if (this.m0) {
            i = gl.M(97.0f);
            i2 = this.i0;
        } else {
            i = this.h0 + this.j0;
            i2 = this.k0;
        }
        int i3 = i + i2;
        int d = m00.d(48.0f, this.q0 - i3, gl.M(40.0f));
        zp9 zp9Var = this.a;
        TextPaint textPaint = this.d0;
        mm9.o(textPaint, gl.M(zp9Var.M - 1));
        this.e0.setTextSize(gl.M(zp9Var.M - 3));
        String str = "";
        TLRPC.Document document = this.Z;
        if (document == null) {
            C = "";
        } else {
            C = vd4.C(document);
        }
        CharSequence ellipsize = TextUtils.ellipsize(C, textPaint, d, TextUtils.TruncateAt.END);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        this.f0 = new StaticLayout(ellipsize, this.d0, d, alignment, 1.0f, 0.0f, false);
        if (document != null) {
            str = gl.j0(document.size, false, false);
        }
        this.g0 = new StaticLayout(str, this.e0, d, alignment, 1.0f, 0.0f, false);
    }

    public final void m0(boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        zp9 zp9Var = this.a;
        boolean z2 = this.m0;
        RadialProgress2 radialProgress2 = this.a0;
        if (z2) {
            radialProgress2.g(ctb.cf, ctb.df, ctb.ef, ctb.ff);
            radialProgress2.d = ctb.v0(ctb.Yd, zp9Var.D);
        } else {
            if (zp9Var.D()) {
                i = ctb.Ec;
            } else {
                i = ctb.Ze;
            }
            if (zp9Var.D()) {
                i2 = ctb.Fc;
            } else {
                i2 = ctb.af;
            }
            if (zp9Var.D()) {
                i3 = ctb.Gb;
            } else {
                i3 = ctb.ld;
            }
            if (zp9Var.D()) {
                i4 = ctb.Hb;
            } else {
                i4 = ctb.md;
            }
            radialProgress2.g(i, i2, i3, i4);
            if (zp9Var.D()) {
                i5 = ctb.uc;
            } else {
                i5 = ctb.se;
            }
            radialProgress2.d = ctb.v0(i5, zp9Var.D);
        }
        String s = vd4.s(null, this.Z);
        File k0 = k0();
        int i6 = 4;
        if (k0 != null && k0.exists()) {
            tr3.q(zp9Var.a).v(this);
            this.n0 = (byte) 0;
            if (!z2) {
                i6 = 5;
            }
            radialProgress2.setIcon(i6, false, z);
        } else if (!TextUtils.isEmpty(s)) {
            tr3.q(zp9Var.a).a(s, null, this);
            float f = 0.0f;
            if (vd4.H(zp9Var.a).U(s)) {
                this.n0 = (byte) 2;
                Float s2 = iq5.z().s(s);
                if (s2 != null) {
                    f = s2.floatValue();
                }
                radialProgress2.o(z, f);
                radialProgress2.setIcon(3, true, z);
            } else {
                this.n0 = (byte) 1;
                radialProgress2.o(z, 0.0f);
                radialProgress2.setIcon(2, false, z);
            }
        } else {
            radialProgress2.setIcon(4, false, z);
        }
        View view = this.Y;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override
    public final void l(long j, long j2) {
    }
}
