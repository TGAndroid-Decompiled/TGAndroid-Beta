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
public final class im8 extends jf0 implements i2a, wq3, qrb {
    public byte E;
    public int F;
    public int G;
    public boolean H;
    public StaticLayout I;
    public int J;
    public int K;
    public int L;
    public boolean f;
    public a77 h;
    public int n;
    public TextPaint r;
    public j2a s;
    public kz8 w;
    public int x;
    public int y;

    @Override
    public final void A(boolean z) {
        x();
    }

    @Override
    public final void M(String str) {
        x();
    }

    @Override
    public final void g(float f) {
        a77 a77Var = this.h;
        if (a77Var == null) {
            return;
        }
        a77Var.b0 = f;
        MediaController.z().k0(this.h, f);
    }

    public final a77 getMessageObject() {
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
        yq3.q(this.n).v(this);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.h != null) {
            if (!this.f) {
                requestLayout();
                return;
            }
            Point point = hl.q;
            int i = point.y;
            int i2 = point.x;
            if (getParent() instanceof View) {
                View view = (View) getParent();
                int measuredWidth = view.getMeasuredWidth();
                i = view.getMeasuredHeight();
                i2 = measuredWidth;
            }
            xrb.q3.o((int) getY(), i2, i);
            a67 a67Var = xrb.q3;
            int measuredWidth2 = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            if (a67Var != null) {
                a67Var.setBounds(0, 0, measuredWidth2, measuredHeight);
            }
            xrb.q3.draw(canvas);
            if (this.h == null) {
                return;
            }
            canvas.save();
            byte b = this.E;
            if (b != 0 && b != 1) {
                canvas.translate(hl.M(12.0f) + this.x, this.y);
                kz8 kz8Var = this.w;
                float f = kz8Var.e / 2;
                float f2 = kz8Var.f / 2.0f;
                canvas.drawRect(0.0f, f - f2, kz8Var.d, f2 + f, kz8Var.a);
                float f3 = kz8Var.e / 2;
                canvas.drawRect(0.0f, f3 - f2, kz8Var.c * kz8Var.d, f2 + f3, kz8Var.b);
            } else {
                canvas.translate(this.x, this.y);
                this.s.b(canvas);
            }
            canvas.restore();
            byte b2 = this.E;
            this.r.setColor(-6182221);
            Drawable drawable = xrb.U4[b2][this.H ? 1 : 0];
            int M = hl.M(36.0f);
            jf0.s(((M - drawable.getIntrinsicWidth()) / 2) + this.F, ((M - drawable.getIntrinsicHeight()) / 2) + this.G, drawable);
            drawable.draw(canvas);
            canvas.save();
            canvas.translate(this.J, hl.M(18.0f));
            this.I.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        kz8 kz8Var = this.w;
        if (this.h != null) {
            this.x = hl.M(54.0f);
            this.F = hl.M(10.0f);
            this.J = (getMeasuredWidth() - this.K) - hl.M(16.0f);
            this.s.h((getMeasuredWidth() - hl.M(70.0f)) - this.K, hl.M(30.0f));
            kz8Var.d = (getMeasuredWidth() - hl.M(94.0f)) - this.K;
            kz8Var.e = hl.M(30.0f);
            this.y = hl.M(13.0f);
            this.G = hl.M(10.0f);
            y();
            if (!z && this.f) {
                return;
            }
            this.f = true;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), hl.M(56.0f));
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.im8.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setMessageObject(a77 a77Var) {
        if (this.h != a77Var) {
            this.n = a77Var.K1;
            j2a j2aVar = this.s;
            int i = xrb.le;
            int w0 = xrb.w0(null, i, false);
            int w02 = xrb.w0(null, i, false);
            int i2 = xrb.oe;
            j2aVar.f(w0, w02, xrb.w0(null, i2, false), xrb.w0(null, i2, false), xrb.w0(null, xrb.ne, false));
            kz8 kz8Var = this.w;
            kz8Var.a.setColor(-2497813);
            kz8Var.b.setColor(-7944712);
            this.h = a77Var;
            this.f = false;
            requestLayout();
        }
        x();
    }

    @Override
    public final void updateColors() {
        try {
            j2a j2aVar = this.s;
            if (j2aVar != null && this.h != null) {
                int i = xrb.le;
                int w0 = xrb.w0(null, i, false);
                int w02 = xrb.w0(null, i, false);
                int i2 = xrb.oe;
                j2aVar.f(w0, w02, xrb.w0(null, i2, false), xrb.w0(null, i2, false), xrb.w0(null, xrb.ne, false));
                invalidate();
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    public final void x() {
        kz8 kz8Var = this.w;
        String S0 = this.h.S0();
        zc4.H(this.n);
        boolean exists = zc4.N(this.h.k, false, true).exists();
        int i = this.n;
        if (exists) {
            yq3.q(i).v(this);
            boolean H = MediaController.z().H(this.h);
            if (H && (!H || !MediaController.z().G())) {
                this.E = (byte) 1;
            } else {
                this.E = (byte) 0;
            }
            kz8Var.a(0.0f);
        } else {
            yq3.q(i).a(S0, null, this);
            if (!zc4.H(this.n).T(S0)) {
                this.E = (byte) 2;
                kz8Var.a(0.0f);
            } else {
                this.E = (byte) 3;
                Float s = lp5.z().s(S0);
                if (s != null) {
                    kz8Var.a(s.floatValue());
                } else {
                    kz8Var.a(0.0f);
                }
            }
        }
        y();
    }

    public final void y() {
        int i;
        TextPaint textPaint = this.r;
        a77 a77Var = this.h;
        if (a77Var == null) {
            return;
        }
        j2a j2aVar = this.s;
        if (!j2aVar.e) {
            j2aVar.g(a77Var.b0);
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
        String h0 = hl.h0(i, true, false);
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
