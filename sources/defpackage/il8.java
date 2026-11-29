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
public final class il8 extends jg0 implements j1a, qr3, tqb {
    public byte E;
    public int F;
    public int G;
    public boolean H;
    public StaticLayout I;
    public int J;
    public int K;
    public int L;
    public boolean f;
    public s67 h;
    public int n;
    public TextPaint r;
    public k1a s;
    public ky8 w;
    public int x;
    public int y;

    @Override
    public final void A(boolean z) {
        x();
    }

    @Override
    public final void N(String str) {
        x();
    }

    @Override
    public final void g(float f) {
        s67 s67Var = this.h;
        if (s67Var == null) {
            return;
        }
        s67Var.b0 = f;
        MediaController.z().k0(this.h, f);
    }

    public final s67 getMessageObject() {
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
            x();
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
            Point point = hm.q;
            int i = point.y;
            int i2 = point.x;
            if (getParent() instanceof View) {
                View view = (View) getParent();
                int measuredWidth = view.getMeasuredWidth();
                i = view.getMeasuredHeight();
                i2 = measuredWidth;
            }
            brb.q3.o((int) getY(), i2, i);
            s57 s57Var = brb.q3;
            int measuredWidth2 = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            if (s57Var != null) {
                s57Var.setBounds(0, 0, measuredWidth2, measuredHeight);
            }
            brb.q3.draw(canvas);
            if (this.h == null) {
                return;
            }
            canvas.save();
            byte b = this.E;
            if (b != 0 && b != 1) {
                canvas.translate(hm.L(12.0f) + this.x, this.y);
                ky8 ky8Var = this.w;
                float f = ky8Var.e / 2;
                float f2 = ky8Var.f / 2.0f;
                canvas.drawRect(0.0f, f - f2, ky8Var.d, f2 + f, ky8Var.a);
                float f3 = ky8Var.e / 2;
                canvas.drawRect(0.0f, f3 - f2, ky8Var.c * ky8Var.d, f2 + f3, ky8Var.b);
            } else {
                canvas.translate(this.x, this.y);
                this.s.b(canvas);
            }
            canvas.restore();
            byte b2 = this.E;
            this.r.setColor(-6182221);
            Drawable drawable = brb.U4[b2][this.H ? 1 : 0];
            int L = hm.L(36.0f);
            jg0.s(((L - drawable.getIntrinsicWidth()) / 2) + this.F, ((L - drawable.getIntrinsicHeight()) / 2) + this.G, drawable);
            drawable.draw(canvas);
            canvas.save();
            canvas.translate(this.J, hm.L(18.0f));
            this.I.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ky8 ky8Var = this.w;
        if (this.h != null) {
            this.x = hm.L(54.0f);
            this.F = hm.L(10.0f);
            this.J = (getMeasuredWidth() - this.K) - hm.L(16.0f);
            this.s.h((getMeasuredWidth() - hm.L(70.0f)) - this.K, hm.L(30.0f));
            ky8Var.d = (getMeasuredWidth() - hm.L(94.0f)) - this.K;
            ky8Var.e = hm.L(30.0f);
            this.y = hm.L(13.0f);
            this.G = hm.L(10.0f);
            y();
            if (!z && this.f) {
                return;
            }
            this.f = true;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), hm.L(56.0f));
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.il8.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setMessageObject(s67 s67Var) {
        if (this.h != s67Var) {
            this.n = s67Var.K1;
            k1a k1aVar = this.s;
            int i = brb.le;
            int w0 = brb.w0(null, i, false);
            int w02 = brb.w0(null, i, false);
            int i2 = brb.oe;
            k1aVar.f(w0, w02, brb.w0(null, i2, false), brb.w0(null, i2, false), brb.w0(null, brb.ne, false));
            ky8 ky8Var = this.w;
            ky8Var.a.setColor(-2497813);
            ky8Var.b.setColor(-7944712);
            this.h = s67Var;
            this.f = false;
            requestLayout();
        }
        x();
    }

    @Override
    public final void updateColors() {
        try {
            k1a k1aVar = this.s;
            if (k1aVar != null && this.h != null) {
                int i = brb.le;
                int w0 = brb.w0(null, i, false);
                int w02 = brb.w0(null, i, false);
                int i2 = brb.oe;
                k1aVar.f(w0, w02, brb.w0(null, i2, false), brb.w0(null, i2, false), brb.w0(null, brb.ne, false));
                invalidate();
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    public final void x() {
        ky8 ky8Var = this.w;
        String S0 = this.h.S0();
        ad4.G(this.n);
        boolean exists = ad4.M(this.h.k, false, true).exists();
        int i = this.n;
        if (exists) {
            sr3.q(i).v(this);
            boolean H = MediaController.z().H(this.h);
            if (H && (!H || !MediaController.z().G())) {
                this.E = (byte) 1;
            } else {
                this.E = (byte) 0;
            }
            ky8Var.a(0.0f);
        } else {
            sr3.q(i).a(S0, null, this);
            if (!ad4.G(this.n).S(S0)) {
                this.E = (byte) 2;
                ky8Var.a(0.0f);
            } else {
                this.E = (byte) 3;
                Float s = dp5.z().s(S0);
                if (s != null) {
                    ky8Var.a(s.floatValue());
                } else {
                    ky8Var.a(0.0f);
                }
            }
        }
        y();
    }

    public final void y() {
        int i;
        TextPaint textPaint = this.r;
        s67 s67Var = this.h;
        if (s67Var == null) {
            return;
        }
        k1a k1aVar = this.s;
        if (!k1aVar.e) {
            k1aVar.g(s67Var.b0);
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
        String g0 = hm.g0(i, true, false);
        this.K = (int) Math.ceil(textPaint.measureText(g0));
        this.I = new StaticLayout(g0, textPaint, this.K, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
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
