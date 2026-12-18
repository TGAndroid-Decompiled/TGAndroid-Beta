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
public final class h0a extends yz9 implements zv3 {
    public final TLRPC.Document c0;
    public final RadialProgress2 d0;
    public final ImageReceiver e0;
    public final Paint f0;
    public final TextPaint g0;
    public final TextPaint h0;
    public StaticLayout i0;
    public StaticLayout j0;
    public final int k0;
    public final int l0;
    public final int m0;
    public final int n0;
    public final RectF o0;
    public final boolean p0;
    public byte q0;
    public boolean r0;
    public boolean s0;
    public int t0;
    public final int u0;

    public h0a(d1a d1aVar, Rect rect, int i, TL_iv.pageBlockDocument pageblockdocument) {
        super(d1aVar, rect, i);
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.e0 = imageReceiver;
        this.f0 = new Paint(1);
        this.g0 = new TextPaint(1);
        this.h0 = new TextPaint(1);
        int M = cm.M(16.0f);
        this.k0 = M;
        int M2 = cm.M(9.0f);
        int M3 = cm.M(42.0f);
        this.m0 = M3;
        this.n0 = cm.M(14.0f);
        this.o0 = new RectF();
        this.t0 = -1;
        TLRPC.Document s = d1aVar.s(pageblockdocument.document_id);
        this.c0 = s;
        int M4 = cm.M(10.0f) + d1aVar.S;
        this.l0 = M4;
        boolean b3 = ug7.b3(s);
        this.p0 = b3;
        this.u0 = bw3.q(d1aVar.a).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(null, null);
        this.d0 = radialProgress2;
        radialProgress2.setCircleRadius(M3 / 2);
        if (b3) {
            M = ((cm.M(86.0f) - M3) / 2) + M4;
            M2 = cm.M(10.0f) + ((cm.M(86.0f) - M3) / 2);
        }
        radialProgress2.o(M, M2, M + M3, M3 + M2);
        imageReceiver.p0(cm.M(6.0f));
        imageReceiver.C1 = true;
        if (b3) {
            TLRPC.PhotoSize x = kj4.x(s.thumbs, 320, false, null, true);
            imageReceiver.h0(M4, cm.M(10.0f), cm.M(86.0f), cm.M(86.0f));
            imageReceiver.c0(x != null ? qy5.c(x, s) : null, "86_86", py5.i(s.thumbs), null, d1aVar.b, 1);
        }
        l0();
        m0(false);
    }

    @Override
    public final void F(boolean z) {
        m0(true);
    }

    @Override
    public final int J() {
        float f;
        Rect rect = this.b;
        int i = rect.top;
        if (this.p0) {
            f = 106.0f;
        } else {
            f = 60.0f;
        }
        return cm.M(f) + i + rect.bottom;
    }

    @Override
    public final int K() {
        int i;
        int i2;
        boolean z = this.p0;
        d1a d1aVar = this.a;
        if (z) {
            i2 = cm.M(86.0f) + (this.l0 - d1aVar.S);
        } else {
            StaticLayout staticLayout = this.j0;
            if (staticLayout != null && staticLayout.getLineCount() > 0) {
                StaticLayout staticLayout2 = this.j0;
                i = (int) Math.ceil(staticLayout2.getLineWidth(staticLayout2.getLineCount() - 1));
            } else {
                i = 0;
            }
            i2 = (this.k0 - d1aVar.S) + this.m0 + this.n0 + i;
        }
        Rect rect = this.b;
        return rect.left + i2 + rect.right;
    }

    @Override
    public final int L() {
        String C;
        String j0;
        int i;
        TLRPC.Document document = this.c0;
        if (document == null) {
            j0 = "";
            C = "";
        } else {
            C = kj4.C(document);
            j0 = cm.j0(document.size, false, false);
        }
        int ceil = (int) Math.ceil(Math.max(this.g0.measureText(C), this.h0.measureText(j0)));
        if (this.p0) {
            i = cm.M(107.0f);
        } else {
            i = this.k0 + this.m0 + this.n0;
        }
        int min = Math.min(this.c, Math.max(cm.M(220.0f), cm.M(48.0f) + i + ceil));
        Rect rect = this.b;
        return rect.left + min + rect.right;
    }

    @Override
    public final void S(String str) {
        this.d0.n(true, 1.0f);
        m0(true);
    }

    @Override
    public final void U() {
        View view = this.b0;
        ImageReceiver imageReceiver = this.e0;
        if (view != null) {
            this.d0.l(view);
            imageReceiver.o0(this.b0);
        }
        imageReceiver.H();
        m0(false);
    }

    @Override
    public final void W() {
        this.e0.J();
        bw3.q(this.a.a).v(this);
    }

    @Override
    public final void X(Canvas canvas) {
        Canvas canvas2;
        int i;
        int i2;
        int i3;
        bf2 bf2Var;
        ve2 ve2Var;
        Drawable drawable;
        int i4;
        TLRPC.Document document = this.c0;
        if (document == null) {
            return;
        }
        if (this.t0 != j0()) {
            l0();
        }
        canvas.save();
        d1a d1aVar = this.a;
        canvas.translate(-d1aVar.S, 0.0f);
        boolean z = this.p0;
        int i5 = this.l0;
        if (z && !this.e0.g(canvas)) {
            if (d1aVar.D()) {
                i4 = j6c.tc;
            } else {
                i4 = j6c.re;
            }
            int u0 = j6c.u0(i4, d1aVar.D);
            Paint paint = this.f0;
            paint.setColor(u0);
            canvas2 = canvas;
            canvas2.drawRoundRect(i5, cm.M(10.0f), cm.M(86.0f) + i5, cm.M(96.0f), cm.M(6.0f), cm.M(6.0f), paint);
        } else {
            canvas2 = canvas;
        }
        this.d0.draw(canvas2);
        if (d1aVar.D()) {
            i = j6c.qc;
        } else {
            i = j6c.oe;
        }
        this.g0.setColor(j6c.u0(i, d1aVar.D));
        if (d1aVar.D()) {
            i2 = j6c.dc;
        } else {
            i2 = j6c.Yd;
        }
        this.h0.setColor(j6c.u0(i2, d1aVar.D));
        if (z) {
            i3 = cm.M(97.0f) + i5;
        } else {
            i3 = this.k0 + this.m0 + this.n0;
        }
        int M = cm.M(11.0f);
        int M2 = cm.M(2.0f);
        canvas2.save();
        float f = i3;
        canvas2.translate(f, M);
        this.i0.draw(canvas2);
        canvas2.restore();
        canvas2.save();
        canvas2.translate(f, M2 + this.i0.getHeight() + M);
        this.j0.draw(canvas2);
        canvas2.restore();
        RectF rectF = this.o0;
        if (document != null && (bf2Var = d1aVar.E) != null && (ve2Var = d1aVar.F) != null && ve2Var.U1(bf2Var)) {
            if (d1aVar.D()) {
                f6c f6cVar = d1aVar.D;
                if (f6cVar != null) {
                    drawable = f6cVar.getDrawable("drawableMsgOutMenu");
                } else {
                    drawable = null;
                }
                if (drawable == null) {
                    drawable = j6c.P0("drawableMsgOutMenu");
                }
            } else {
                drawable = j6c.W3;
            }
            int M3 = (this.t0 + this.b.right) - cm.M(32.0f);
            int M4 = cm.M(7.0f);
            drawable.setBounds(M3, M4, drawable.getIntrinsicWidth() + M3, drawable.getIntrinsicHeight() + M4);
            drawable.draw(canvas2);
            rectF.set(M3 - cm.M(8.0f), 0.0f, cm.M(8.0f) + drawable.getIntrinsicWidth() + M3, cm.M(54.0f));
        } else {
            rectF.setEmpty();
        }
        canvas2.restore();
    }

    @Override
    public final boolean Z(android.view.MotionEvent r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h0a.Z(android.view.MotionEvent):boolean");
    }

    @Override
    public final int getObserverTag() {
        return this.u0;
    }

    @Override
    public final void i(long j, long j2) {
        float min;
        if (j2 <= 0) {
            min = 0.0f;
        } else {
            min = Math.min(1.0f, ((float) j) / ((float) j2));
        }
        this.d0.n(true, min);
        if (this.q0 != 2) {
            m0(true);
        }
    }

    public final int j0() {
        d1a d1aVar = this.a;
        int i = d1aVar.C;
        int i2 = this.c;
        if (i > 0) {
            Rect rect = this.b;
            i2 = Math.min(i2, Math.max(0, (i - rect.left) - rect.right));
        }
        return i2 + d1aVar.S + d1aVar.T;
    }

    public final File k0() {
        TLRPC.Document document = this.c0;
        if (document == null) {
            return null;
        }
        d1a d1aVar = this.a;
        kj4.H(d1aVar.a);
        File L = kj4.L(document, null, false, true);
        if (L != null && L.exists()) {
            return L;
        }
        kj4.H(d1aVar.a);
        return kj4.L(document, null, true, true);
    }

    public final void l0() {
        int i;
        int i2;
        String C;
        this.t0 = j0();
        if (this.p0) {
            i = cm.M(97.0f);
            i2 = this.l0;
        } else {
            i = this.k0 + this.m0;
            i2 = this.n0;
        }
        int i3 = i + i2;
        int d = y40.d(48.0f, this.t0 - i3, cm.M(40.0f));
        d1a d1aVar = this.a;
        TextPaint textPaint = this.g0;
        le9.p(textPaint, cm.M(d1aVar.M - 1));
        this.h0.setTextSize(cm.M(d1aVar.M - 3));
        String str = "";
        TLRPC.Document document = this.c0;
        if (document == null) {
            C = "";
        } else {
            C = kj4.C(document);
        }
        CharSequence ellipsize = TextUtils.ellipsize(C, textPaint, d, TextUtils.TruncateAt.END);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        this.i0 = new StaticLayout(ellipsize, this.g0, d, alignment, 1.0f, 0.0f, false);
        if (document != null) {
            str = cm.j0(document.size, false, false);
        }
        this.j0 = new StaticLayout(str, this.h0, d, alignment, 1.0f, 0.0f, false);
    }

    public final void m0(boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        d1a d1aVar = this.a;
        boolean z2 = this.p0;
        RadialProgress2 radialProgress2 = this.d0;
        if (z2) {
            radialProgress2.f(j6c.We, j6c.Xe, j6c.Ye, j6c.Ze);
            radialProgress2.d = j6c.u0(j6c.Sd, d1aVar.D);
        } else {
            if (d1aVar.D()) {
                i = j6c.yc;
            } else {
                i = j6c.Te;
            }
            if (d1aVar.D()) {
                i2 = j6c.zc;
            } else {
                i2 = j6c.Ue;
            }
            if (d1aVar.D()) {
                i3 = j6c.Ab;
            } else {
                i3 = j6c.fd;
            }
            if (d1aVar.D()) {
                i4 = j6c.Bb;
            } else {
                i4 = j6c.gd;
            }
            radialProgress2.f(i, i2, i3, i4);
            if (d1aVar.D()) {
                i5 = j6c.oc;
            } else {
                i5 = j6c.me;
            }
            radialProgress2.d = j6c.u0(i5, d1aVar.D);
        }
        String s = kj4.s(null, this.c0);
        File k0 = k0();
        int i6 = 4;
        if (k0 != null && k0.exists()) {
            bw3.q(d1aVar.a).v(this);
            this.q0 = (byte) 0;
            if (!z2) {
                i6 = 5;
            }
            radialProgress2.setIcon(i6, false, z);
        } else if (!TextUtils.isEmpty(s)) {
            bw3.q(d1aVar.a).a(s, null, this);
            float f = 0.0f;
            if (kj4.H(d1aVar.a).U(s)) {
                this.q0 = (byte) 2;
                Float s2 = py5.z().s(s);
                if (s2 != null) {
                    f = s2.floatValue();
                }
                radialProgress2.n(z, f);
                radialProgress2.setIcon(3, true, z);
            } else {
                this.q0 = (byte) 1;
                radialProgress2.n(z, 0.0f);
                radialProgress2.setIcon(2, false, z);
            }
        } else {
            radialProgress2.setIcon(4, false, z);
        }
        View view = this.b0;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override
    public final void n(long j, long j2) {
    }
}
