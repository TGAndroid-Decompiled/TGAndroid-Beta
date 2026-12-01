package defpackage;

import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
public final class kn8 extends tf0 implements h3a, qr3, ssb {
    public byte E;
    public int F;
    public int G;
    public boolean H;
    public StaticLayout I;
    public int J;
    public int K;
    public int L;
    public boolean f;
    public z77 h;
    public int n;
    public TextPaint r;
    public i3a s;
    public k09 w;
    public int x;
    public int y;

    @Override
    public final void B(boolean z) {
        w();
    }

    @Override
    public final void N(String str) {
        w();
    }

    @Override
    public final void g(float f) {
        z77 z77Var = this.h;
        if (z77Var == null) {
            return;
        }
        z77Var.b0 = f;
        MediaController.z().k0(this.h, f);
    }

    public final z77 getMessageObject() {
        return this.h;
    }

    @Override
    public int getObserverTag() {
        return this.L;
    }

    @Override
    public final void h(long j, long j2) {
        this.w.a(Math.min(1.0f, ((float) j) / ((float) j2)));
        if (this.E != 3) {
            w();
        }
        invalidate();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        sr3.q(this.n).v(this);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.h != null) {
            if (!this.f) {
                requestLayout();
                return;
            }
            Point point = gl.q;
            int i = point.y;
            int i2 = point.x;
            if (getParent() instanceof View) {
                View view = (View) getParent();
                int measuredWidth = view.getMeasuredWidth();
                i = view.getMeasuredHeight();
                i2 = measuredWidth;
            }
            zsb.q3.o((int) getY(), i2, i);
            y67 y67Var = zsb.q3;
            int measuredWidth2 = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            if (y67Var != null) {
                y67Var.setBounds(0, 0, measuredWidth2, measuredHeight);
            }
            zsb.q3.draw(canvas);
            if (this.h == null) {
                return;
            }
            canvas.save();
            byte b = this.E;
            if (b != 0 && b != 1) {
                canvas.translate(gl.M(12.0f) + this.x, this.y);
                k09 k09Var = this.w;
                float f = k09Var.e / 2;
                float f2 = k09Var.f / 2.0f;
                canvas.drawRect(0.0f, f - f2, k09Var.d, f2 + f, k09Var.a);
                float f3 = k09Var.e / 2;
                canvas.drawRect(0.0f, f3 - f2, k09Var.c * k09Var.d, f2 + f3, k09Var.b);
            } else {
                canvas.translate(this.x, this.y);
                this.s.b(canvas);
            }
            canvas.restore();
            byte b2 = this.E;
            this.r.setColor(-6182221);
            Drawable drawable = zsb.U4[b2][this.H ? 1 : 0];
            int M = gl.M(36.0f);
            tf0.s(((M - drawable.getIntrinsicWidth()) / 2) + this.F, ((M - drawable.getIntrinsicHeight()) / 2) + this.G, drawable);
            drawable.draw(canvas);
            canvas.save();
            canvas.translate(this.J, gl.M(18.0f));
            this.I.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        k09 k09Var = this.w;
        if (this.h != null) {
            this.x = gl.M(54.0f);
            this.F = gl.M(10.0f);
            this.J = (getMeasuredWidth() - this.K) - gl.M(16.0f);
            this.s.h((getMeasuredWidth() - gl.M(70.0f)) - this.K, gl.M(30.0f));
            k09Var.d = (getMeasuredWidth() - gl.M(94.0f)) - this.K;
            k09Var.e = gl.M(30.0f);
            this.y = gl.M(13.0f);
            this.G = gl.M(10.0f);
            x();
            if (!z && this.f) {
                return;
            }
            this.f = true;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), gl.M(56.0f));
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kn8.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setMessageObject(z77 z77Var) {
        if (this.h != z77Var) {
            this.n = z77Var.K1;
            i3a i3aVar = this.s;
            int i = zsb.le;
            int w0 = zsb.w0(null, i, false);
            int w02 = zsb.w0(null, i, false);
            int i2 = zsb.oe;
            i3aVar.f(w0, w02, zsb.w0(null, i2, false), zsb.w0(null, i2, false), zsb.w0(null, zsb.ne, false));
            k09 k09Var = this.w;
            k09Var.a.setColor(-2497813);
            k09Var.b.setColor(-7944712);
            this.h = z77Var;
            this.f = false;
            requestLayout();
        }
        w();
    }

    @Override
    public final void updateColors() {
        try {
            i3a i3aVar = this.s;
            if (i3aVar != null && this.h != null) {
                int i = zsb.le;
                int w0 = zsb.w0(null, i, false);
                int w02 = zsb.w0(null, i, false);
                int i2 = zsb.oe;
                i3aVar.f(w0, w02, zsb.w0(null, i2, false), zsb.w0(null, i2, false), zsb.w0(null, zsb.ne, false));
                invalidate();
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    public final void w() {
        k09 k09Var = this.w;
        String S0 = this.h.S0();
        ud4.H(this.n);
        boolean exists = ud4.O(this.h.k, false, true).exists();
        int i = this.n;
        if (exists) {
            sr3.q(i).v(this);
            boolean H = MediaController.z().H(this.h);
            if (H && (!H || !MediaController.z().G())) {
                this.E = (byte) 1;
            } else {
                this.E = (byte) 0;
            }
            k09Var.a(0.0f);
        } else {
            sr3.q(i).a(S0, null, this);
            if (!ud4.H(this.n).U(S0)) {
                this.E = (byte) 2;
                k09Var.a(0.0f);
            } else {
                this.E = (byte) 3;
                Float s = hq5.z().s(S0);
                if (s != null) {
                    k09Var.a(s.floatValue());
                } else {
                    k09Var.a(0.0f);
                }
            }
        }
        x();
    }

    public final void x() {
        int i;
        TextPaint textPaint = this.r;
        z77 z77Var = this.h;
        if (z77Var == null) {
            return;
        }
        i3a i3aVar = this.s;
        if (!i3aVar.e) {
            i3aVar.g(z77Var.b0);
        }
        if (!MediaController.z().H(this.h)) {
            int i2 = 0;
            while (true) {
                if (i2 < this.h.F0().attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute = this.h.F0().attributes.get(i2);
                    if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                        i = (int) documentAttribute.duration;
                        break;
                    }
                    i2++;
                } else {
                    i = 0;
                    break;
                }
            }
        } else {
            i = this.h.i0;
        }
        String h0 = gl.h0(i, true, false);
        this.K = (int) Math.ceil(textPaint.measureText(h0));
        this.I = new StaticLayout(h0, textPaint, this.K, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void i(float f) {
    }

    @Override
    public final void l(long j, long j2) {
    }
}
