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
public final class um9 extends lm9 implements tq3 {
    public final TLRPC.Document X;
    public final RadialProgress2 Y;
    public final ImageReceiver Z;
    public final Paint a0;
    public final TextPaint b0;
    public final TextPaint c0;
    public StaticLayout d0;
    public StaticLayout e0;
    public final int f0;
    public final int g0;
    public final int h0;
    public final int i0;
    public final RectF j0;
    public final boolean k0;
    public byte l0;
    public boolean m0;
    public boolean n0;
    public int o0;
    public final int p0;

    public um9(pn9 pn9Var, Rect rect, int i, TL_iv.pageBlockDocument pageblockdocument) {
        super(pn9Var, rect, i);
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.Z = imageReceiver;
        this.a0 = new Paint(1);
        this.b0 = new TextPaint(1);
        this.c0 = new TextPaint(1);
        int M = gl.M(16.0f);
        this.f0 = M;
        int M2 = gl.M(9.0f);
        int M3 = gl.M(42.0f);
        this.h0 = M3;
        this.i0 = gl.M(14.0f);
        this.j0 = new RectF();
        this.o0 = -1;
        TLRPC.Document s = pn9Var.s(pageblockdocument.document_id);
        this.X = s;
        int M4 = gl.M(10.0f) + pn9Var.S;
        this.g0 = M4;
        boolean W2 = y57.W2(s);
        this.k0 = W2;
        this.p0 = vq3.q(pn9Var.a).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(null, null);
        this.Y = radialProgress2;
        radialProgress2.setCircleRadius(M3 / 2);
        if (W2) {
            M = ((gl.M(86.0f) - M3) / 2) + M4;
            M2 = gl.M(10.0f) + ((gl.M(86.0f) - M3) / 2);
        }
        radialProgress2.p(M, M2, M + M3, M3 + M2);
        imageReceiver.q0(gl.M(6.0f));
        imageReceiver.A1 = true;
        if (W2) {
            TLRPC.PhotoSize x = tc4.x(s.thumbs, 320, false, null, true);
            imageReceiver.i0(M4, gl.M(10.0f), gl.M(86.0f), gl.M(86.0f));
            imageReceiver.d0(x != null ? io5.c(x, s) : null, "86_86", ho5.i(s.thumbs), null, pn9Var.b, 1);
        }
        j0();
        k0(false);
    }

    @Override
    public final void B(boolean z) {
        k0(true);
    }

    @Override
    public final int H() {
        float f;
        Rect rect = this.b;
        int i = rect.top;
        if (this.k0) {
            f = 106.0f;
        } else {
            f = 60.0f;
        }
        return gl.M(f) + i + rect.bottom;
    }

    @Override
    public final int I() {
        int i;
        int i2;
        boolean z = this.k0;
        pn9 pn9Var = this.a;
        if (z) {
            i2 = gl.M(86.0f) + (this.g0 - pn9Var.S);
        } else {
            StaticLayout staticLayout = this.e0;
            if (staticLayout != null && staticLayout.getLineCount() > 0) {
                StaticLayout staticLayout2 = this.e0;
                i = (int) Math.ceil(staticLayout2.getLineWidth(staticLayout2.getLineCount() - 1));
            } else {
                i = 0;
            }
            i2 = (this.f0 - pn9Var.S) + this.h0 + this.i0 + i;
        }
        Rect rect = this.b;
        return rect.left + i2 + rect.right;
    }

    @Override
    public final int J() {
        String C;
        String j0;
        int i;
        TLRPC.Document document = this.X;
        if (document == null) {
            j0 = "";
            C = "";
        } else {
            C = tc4.C(document);
            j0 = gl.j0(document.size, false, false);
        }
        int ceil = (int) Math.ceil(Math.max(this.b0.measureText(C), this.c0.measureText(j0)));
        if (this.k0) {
            i = gl.M(107.0f);
        } else {
            i = this.f0 + this.h0 + this.i0;
        }
        int min = Math.min(this.c, Math.max(gl.M(220.0f), gl.M(48.0f) + i + ceil));
        Rect rect = this.b;
        return rect.left + min + rect.right;
    }

    @Override
    public final void M(String str) {
        this.Y.o(true, 1.0f);
        k0(true);
    }

    @Override
    public final void S() {
        View view = this.W;
        ImageReceiver imageReceiver = this.Z;
        if (view != null) {
            this.Y.m(view);
            imageReceiver.p0(this.W);
        }
        imageReceiver.I();
        k0(false);
    }

    @Override
    public final void U() {
        this.Z.K();
        vq3.q(this.a.a).v(this);
    }

    @Override
    public final void V(Canvas canvas) {
        int i;
        int i2;
        int i3;
        ec2 ec2Var;
        yb2 yb2Var;
        int i4;
        TLRPC.Document document = this.X;
        if (document == null) {
            return;
        }
        if (this.o0 != h0()) {
            j0();
        }
        canvas.save();
        pn9 pn9Var = this.a;
        canvas.translate(-pn9Var.S, 0.0f);
        Drawable drawable = null;
        boolean z = this.k0;
        int i5 = this.g0;
        if (z && !this.Z.h(canvas, null)) {
            if (pn9Var.D()) {
                i4 = pqb.zc;
            } else {
                i4 = pqb.xe;
            }
            int v0 = pqb.v0(i4, pn9Var.D);
            Paint paint = this.a0;
            paint.setColor(v0);
            canvas.drawRoundRect(i5, gl.M(10.0f), gl.M(86.0f) + i5, gl.M(96.0f), gl.M(6.0f), gl.M(6.0f), paint);
        }
        this.Y.draw(canvas);
        if (pn9Var.D()) {
            i = pqb.wc;
        } else {
            i = pqb.ue;
        }
        this.b0.setColor(pqb.v0(i, pn9Var.D));
        if (pn9Var.D()) {
            i2 = pqb.jc;
        } else {
            i2 = pqb.ee;
        }
        this.c0.setColor(pqb.v0(i2, pn9Var.D));
        if (z) {
            i3 = gl.M(97.0f) + i5;
        } else {
            i3 = this.f0 + this.h0 + this.i0;
        }
        int M = gl.M(11.0f);
        int M2 = gl.M(2.0f);
        canvas.save();
        float f = i3;
        canvas.translate(f, M);
        this.d0.draw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate(f, M2 + this.d0.getHeight() + M);
        this.e0.draw(canvas);
        canvas.restore();
        RectF rectF = this.j0;
        if (document != null && (ec2Var = pn9Var.E) != null && (yb2Var = pn9Var.F) != null && yb2Var.W1(ec2Var)) {
            if (pn9Var.D()) {
                kqb kqbVar = pn9Var.D;
                if (kqbVar != null) {
                    drawable = kqbVar.getDrawable("drawableMsgOutMenu");
                }
                if (drawable == null) {
                    drawable = pqb.P0("drawableMsgOutMenu");
                }
            } else {
                drawable = pqb.c4;
            }
            int M3 = (this.o0 + this.b.right) - gl.M(32.0f);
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
    public final boolean X(android.view.MotionEvent r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.um9.X(android.view.MotionEvent):boolean");
    }

    @Override
    public final int getObserverTag() {
        return this.p0;
    }

    public final int h0() {
        pn9 pn9Var = this.a;
        int i = pn9Var.C;
        int i2 = this.c;
        if (i > 0) {
            Rect rect = this.b;
            i2 = Math.min(i2, Math.max(0, (i - rect.left) - rect.right));
        }
        return i2 + pn9Var.S + pn9Var.T;
    }

    @Override
    public final void i(long j, long j2) {
        float min;
        if (j2 <= 0) {
            min = 0.0f;
        } else {
            min = Math.min(1.0f, ((float) j) / ((float) j2));
        }
        this.Y.o(true, min);
        if (this.l0 != 2) {
            k0(true);
        }
    }

    public final File i0() {
        TLRPC.Document document = this.X;
        if (document == null) {
            return null;
        }
        pn9 pn9Var = this.a;
        tc4.H(pn9Var.a);
        File K = tc4.K(document, null, false, true);
        if (K != null && K.exists()) {
            return K;
        }
        tc4.H(pn9Var.a);
        return tc4.K(document, null, true, true);
    }

    public final void j0() {
        int i;
        int i2;
        String C;
        this.o0 = h0();
        if (this.k0) {
            i = gl.M(97.0f);
            i2 = this.g0;
        } else {
            i = this.f0 + this.h0;
            i2 = this.i0;
        }
        int i3 = i + i2;
        int d = b00.d(48.0f, this.o0 - i3, gl.M(40.0f));
        pn9 pn9Var = this.a;
        TextPaint textPaint = this.b0;
        ck9.p(textPaint, gl.M(pn9Var.M - 1));
        this.c0.setTextSize(gl.M(pn9Var.M - 3));
        String str = "";
        TLRPC.Document document = this.X;
        if (document == null) {
            C = "";
        } else {
            C = tc4.C(document);
        }
        CharSequence ellipsize = TextUtils.ellipsize(C, textPaint, d, TextUtils.TruncateAt.END);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        this.d0 = new StaticLayout(ellipsize, this.b0, d, alignment, 1.0f, 0.0f, false);
        if (document != null) {
            str = gl.j0(document.size, false, false);
        }
        this.e0 = new StaticLayout(str, this.c0, d, alignment, 1.0f, 0.0f, false);
    }

    public final void k0(boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        pn9 pn9Var = this.a;
        boolean z2 = this.k0;
        RadialProgress2 radialProgress2 = this.Y;
        if (z2) {
            radialProgress2.g(pqb.cf, pqb.df, pqb.ef, pqb.ff);
            radialProgress2.d = pqb.v0(pqb.Yd, pn9Var.D);
        } else {
            if (pn9Var.D()) {
                i = pqb.Ec;
            } else {
                i = pqb.Ze;
            }
            if (pn9Var.D()) {
                i2 = pqb.Fc;
            } else {
                i2 = pqb.af;
            }
            if (pn9Var.D()) {
                i3 = pqb.Gb;
            } else {
                i3 = pqb.ld;
            }
            if (pn9Var.D()) {
                i4 = pqb.Hb;
            } else {
                i4 = pqb.md;
            }
            radialProgress2.g(i, i2, i3, i4);
            if (pn9Var.D()) {
                i5 = pqb.uc;
            } else {
                i5 = pqb.se;
            }
            radialProgress2.d = pqb.v0(i5, pn9Var.D);
        }
        String s = tc4.s(null, this.X);
        File i0 = i0();
        int i6 = 4;
        if (i0 != null && i0.exists()) {
            vq3.q(pn9Var.a).v(this);
            this.l0 = (byte) 0;
            if (!z2) {
                i6 = 5;
            }
            radialProgress2.setIcon(i6, false, z);
        } else if (!TextUtils.isEmpty(s)) {
            vq3.q(pn9Var.a).a(s, null, this);
            float f = 0.0f;
            if (tc4.H(pn9Var.a).T(s)) {
                this.l0 = (byte) 2;
                Float s2 = ho5.z().s(s);
                if (s2 != null) {
                    f = s2.floatValue();
                }
                radialProgress2.o(z, f);
                radialProgress2.setIcon(3, true, z);
            } else {
                this.l0 = (byte) 1;
                radialProgress2.o(z, 0.0f);
                radialProgress2.setIcon(2, false, z);
            }
        } else {
            radialProgress2.setIcon(4, false, z);
        }
        View view = this.W;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override
    public final void l(long j, long j2) {
    }
}
