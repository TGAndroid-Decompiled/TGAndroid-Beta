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
public final class it9 extends zs9 implements jt3 {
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

    public it9(du9 du9Var, Rect rect, int i, TL_iv.pageBlockDocument pageblockdocument) {
        super(du9Var, rect, i);
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.b0 = imageReceiver;
        this.c0 = new Paint(1);
        this.d0 = new TextPaint(1);
        this.e0 = new TextPaint(1);
        int M = bm.M(16.0f);
        this.h0 = M;
        int M2 = bm.M(9.0f);
        int M3 = bm.M(42.0f);
        this.j0 = M3;
        this.k0 = bm.M(14.0f);
        this.l0 = new RectF();
        this.q0 = -1;
        TLRPC.Document s = du9Var.s(pageblockdocument.document_id);
        this.Z = s;
        int M4 = bm.M(10.0f) + du9Var.S;
        this.i0 = M4;
        boolean Y2 = bb7.Y2(s);
        this.m0 = Y2;
        this.r0 = lt3.q(du9Var.a).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(null, null);
        this.a0 = radialProgress2;
        radialProgress2.setCircleRadius(M3 / 2);
        if (Y2) {
            M = ((bm.M(86.0f) - M3) / 2) + M4;
            M2 = bm.M(10.0f) + ((bm.M(86.0f) - M3) / 2);
        }
        radialProgress2.o(M, M2, M + M3, M3 + M2);
        imageReceiver.q0(bm.M(6.0f));
        imageReceiver.A1 = true;
        if (Y2) {
            TLRPC.PhotoSize x = xf4.x(s.thumbs, 320, false, null, true);
            imageReceiver.i0(M4, bm.M(10.0f), bm.M(86.0f), bm.M(86.0f));
            imageReceiver.d0(x != null ? tt5.c(x, s) : null, "86_86", st5.i(s.thumbs), null, du9Var.b, 1);
        }
        l0();
        m0(false);
    }

    @Override
    public final void C(boolean z) {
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
        return bm.M(f) + i + rect.bottom;
    }

    @Override
    public final int K() {
        int i;
        int i2;
        boolean z = this.m0;
        du9 du9Var = this.a;
        if (z) {
            i2 = bm.M(86.0f) + (this.i0 - du9Var.S);
        } else {
            StaticLayout staticLayout = this.g0;
            if (staticLayout != null && staticLayout.getLineCount() > 0) {
                StaticLayout staticLayout2 = this.g0;
                i = (int) Math.ceil(staticLayout2.getLineWidth(staticLayout2.getLineCount() - 1));
            } else {
                i = 0;
            }
            i2 = (this.h0 - du9Var.S) + this.j0 + this.k0 + i;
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
            C = xf4.C(document);
            j0 = bm.j0(document.size, false, false);
        }
        int ceil = (int) Math.ceil(Math.max(this.d0.measureText(C), this.e0.measureText(j0)));
        if (this.m0) {
            i = bm.M(107.0f);
        } else {
            i = this.h0 + this.j0 + this.k0;
        }
        int min = Math.min(this.c, Math.max(bm.M(220.0f), bm.M(48.0f) + i + ceil));
        Rect rect = this.b;
        return rect.left + min + rect.right;
    }

    @Override
    public final void O(String str) {
        this.a0.n(true, 1.0f);
        m0(true);
    }

    @Override
    public final void U() {
        View view = this.Y;
        ImageReceiver imageReceiver = this.b0;
        if (view != null) {
            this.a0.l(view);
            imageReceiver.p0(this.Y);
        }
        imageReceiver.I();
        m0(false);
    }

    @Override
    public final void W() {
        this.b0.K();
        lt3.q(this.a.a).v(this);
    }

    @Override
    public final void X(Canvas canvas) {
        int i;
        int i2;
        int i3;
        yd2 yd2Var;
        sd2 sd2Var;
        int i4;
        TLRPC.Document document = this.Z;
        if (document == null) {
            return;
        }
        if (this.q0 != j0()) {
            l0();
        }
        canvas.save();
        du9 du9Var = this.a;
        canvas.translate(-du9Var.S, 0.0f);
        Drawable drawable = null;
        boolean z = this.m0;
        int i5 = this.i0;
        if (z && !this.b0.h(canvas, null)) {
            if (du9Var.D()) {
                i4 = eyb.tc;
            } else {
                i4 = eyb.re;
            }
            int u0 = eyb.u0(i4, du9Var.D);
            Paint paint = this.c0;
            paint.setColor(u0);
            canvas.drawRoundRect(i5, bm.M(10.0f), bm.M(86.0f) + i5, bm.M(96.0f), bm.M(6.0f), bm.M(6.0f), paint);
        }
        this.a0.draw(canvas);
        if (du9Var.D()) {
            i = eyb.qc;
        } else {
            i = eyb.oe;
        }
        this.d0.setColor(eyb.u0(i, du9Var.D));
        if (du9Var.D()) {
            i2 = eyb.dc;
        } else {
            i2 = eyb.Yd;
        }
        this.e0.setColor(eyb.u0(i2, du9Var.D));
        if (z) {
            i3 = bm.M(97.0f) + i5;
        } else {
            i3 = this.h0 + this.j0 + this.k0;
        }
        int M = bm.M(11.0f);
        int M2 = bm.M(2.0f);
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
        if (document != null && (yd2Var = du9Var.E) != null && (sd2Var = du9Var.F) != null && sd2Var.k2(yd2Var)) {
            if (du9Var.D()) {
                ayb aybVar = du9Var.D;
                if (aybVar != null) {
                    drawable = aybVar.getDrawable("drawableMsgOutMenu");
                }
                if (drawable == null) {
                    drawable = eyb.P0("drawableMsgOutMenu");
                }
            } else {
                drawable = eyb.W3;
            }
            int M3 = (this.q0 + this.b.right) - bm.M(32.0f);
            int M4 = bm.M(7.0f);
            drawable.setBounds(M3, M4, drawable.getIntrinsicWidth() + M3, drawable.getIntrinsicHeight() + M4);
            drawable.draw(canvas);
            rectF.set(M3 - bm.M(8.0f), 0.0f, bm.M(8.0f) + drawable.getIntrinsicWidth() + M3, bm.M(54.0f));
        } else {
            rectF.setEmpty();
        }
        canvas.restore();
    }

    @Override
    public final boolean Z(android.view.MotionEvent r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.it9.Z(android.view.MotionEvent):boolean");
    }

    @Override
    public final int getObserverTag() {
        return this.r0;
    }

    @Override
    public final void i(long j, long j2) {
        float min;
        if (j2 <= 0) {
            min = 0.0f;
        } else {
            min = Math.min(1.0f, ((float) j) / ((float) j2));
        }
        this.a0.n(true, min);
        if (this.n0 != 2) {
            m0(true);
        }
    }

    public final int j0() {
        du9 du9Var = this.a;
        int i = du9Var.C;
        int i2 = this.c;
        if (i > 0) {
            Rect rect = this.b;
            i2 = Math.min(i2, Math.max(0, (i - rect.left) - rect.right));
        }
        return i2 + du9Var.S + du9Var.T;
    }

    public final File k0() {
        TLRPC.Document document = this.Z;
        if (document == null) {
            return null;
        }
        du9 du9Var = this.a;
        xf4.H(du9Var.a);
        File L = xf4.L(document, null, false, true);
        if (L != null && L.exists()) {
            return L;
        }
        xf4.H(du9Var.a);
        return xf4.L(document, null, true, true);
    }

    public final void l0() {
        int i;
        int i2;
        String C;
        this.q0 = j0();
        if (this.m0) {
            i = bm.M(97.0f);
            i2 = this.i0;
        } else {
            i = this.h0 + this.j0;
            i2 = this.k0;
        }
        int i3 = i + i2;
        int d = o40.d(48.0f, this.q0 - i3, bm.M(40.0f));
        du9 du9Var = this.a;
        TextPaint textPaint = this.d0;
        qs9.o(textPaint, bm.M(du9Var.M - 1));
        this.e0.setTextSize(bm.M(du9Var.M - 3));
        String str = "";
        TLRPC.Document document = this.Z;
        if (document == null) {
            C = "";
        } else {
            C = xf4.C(document);
        }
        CharSequence ellipsize = TextUtils.ellipsize(C, textPaint, d, TextUtils.TruncateAt.END);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        this.f0 = new StaticLayout(ellipsize, this.d0, d, alignment, 1.0f, 0.0f, false);
        if (document != null) {
            str = bm.j0(document.size, false, false);
        }
        this.g0 = new StaticLayout(str, this.e0, d, alignment, 1.0f, 0.0f, false);
    }

    public final void m0(boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        du9 du9Var = this.a;
        boolean z2 = this.m0;
        RadialProgress2 radialProgress2 = this.a0;
        if (z2) {
            radialProgress2.f(eyb.We, eyb.Xe, eyb.Ye, eyb.Ze);
            radialProgress2.d = eyb.u0(eyb.Sd, du9Var.D);
        } else {
            if (du9Var.D()) {
                i = eyb.yc;
            } else {
                i = eyb.Te;
            }
            if (du9Var.D()) {
                i2 = eyb.zc;
            } else {
                i2 = eyb.Ue;
            }
            if (du9Var.D()) {
                i3 = eyb.Ab;
            } else {
                i3 = eyb.fd;
            }
            if (du9Var.D()) {
                i4 = eyb.Bb;
            } else {
                i4 = eyb.gd;
            }
            radialProgress2.f(i, i2, i3, i4);
            if (du9Var.D()) {
                i5 = eyb.oc;
            } else {
                i5 = eyb.me;
            }
            radialProgress2.d = eyb.u0(i5, du9Var.D);
        }
        String s = xf4.s(null, this.Z);
        File k0 = k0();
        int i6 = 4;
        if (k0 != null && k0.exists()) {
            lt3.q(du9Var.a).v(this);
            this.n0 = (byte) 0;
            if (!z2) {
                i6 = 5;
            }
            radialProgress2.setIcon(i6, false, z);
        } else if (!TextUtils.isEmpty(s)) {
            lt3.q(du9Var.a).a(s, null, this);
            float f = 0.0f;
            if (xf4.H(du9Var.a).U(s)) {
                this.n0 = (byte) 2;
                Float s2 = st5.z().s(s);
                if (s2 != null) {
                    f = s2.floatValue();
                }
                radialProgress2.n(z, f);
                radialProgress2.setIcon(3, true, z);
            } else {
                this.n0 = (byte) 1;
                radialProgress2.n(z, 0.0f);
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
    public final void m(long j, long j2) {
    }
}
