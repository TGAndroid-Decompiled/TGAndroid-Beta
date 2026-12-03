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
public final class do8 extends hg0 implements b4a, ls3, ptb {
    public byte E;
    public int F;
    public int G;
    public boolean H;
    public StaticLayout I;
    public int J;
    public int K;
    public int L;
    public boolean f;
    public u87 h;
    public int n;
    public TextPaint r;
    public c4a s;
    public f19 w;
    public int x;
    public int y;

    @Override
    public final void B(boolean z) {
        v();
    }

    @Override
    public final void O(String str) {
        v();
    }

    @Override
    public final void g(float f) {
        u87 u87Var = this.h;
        if (u87Var == null) {
            return;
        }
        u87Var.b0 = f;
        MediaController.z().k0(this.h, f);
    }

    public final u87 getMessageObject() {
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
            v();
        }
        invalidate();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ns3.q(this.n).v(this);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.h != null) {
            if (!this.f) {
                requestLayout();
                return;
            }
            Point point = pl.q;
            int i = point.y;
            int i2 = point.x;
            if (getParent() instanceof View) {
                View view = (View) getParent();
                int measuredWidth = view.getMeasuredWidth();
                i = view.getMeasuredHeight();
                i2 = measuredWidth;
            }
            wtb.q3.o((int) getY(), i2, i);
            t77 t77Var = wtb.q3;
            int measuredWidth2 = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            if (t77Var != null) {
                t77Var.setBounds(0, 0, measuredWidth2, measuredHeight);
            }
            wtb.q3.draw(canvas);
            if (this.h == null) {
                return;
            }
            canvas.save();
            byte b = this.E;
            if (b != 0 && b != 1) {
                canvas.translate(pl.M(12.0f) + this.x, this.y);
                f19 f19Var = this.w;
                float f = f19Var.e / 2;
                float f2 = f19Var.f / 2.0f;
                canvas.drawRect(0.0f, f - f2, f19Var.d, f2 + f, f19Var.a);
                float f3 = f19Var.e / 2;
                canvas.drawRect(0.0f, f3 - f2, f19Var.c * f19Var.d, f2 + f3, f19Var.b);
            } else {
                canvas.translate(this.x, this.y);
                this.s.b(canvas);
            }
            canvas.restore();
            byte b2 = this.E;
            this.r.setColor(-6182221);
            Drawable drawable = wtb.U4[b2][this.H ? 1 : 0];
            int M = pl.M(36.0f);
            hg0.s(((M - drawable.getIntrinsicWidth()) / 2) + this.F, ((M - drawable.getIntrinsicHeight()) / 2) + this.G, drawable);
            drawable.draw(canvas);
            canvas.save();
            canvas.translate(this.J, pl.M(18.0f));
            this.I.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        f19 f19Var = this.w;
        if (this.h != null) {
            this.x = pl.M(54.0f);
            this.F = pl.M(10.0f);
            this.J = (getMeasuredWidth() - this.K) - pl.M(16.0f);
            this.s.h((getMeasuredWidth() - pl.M(70.0f)) - this.K, pl.M(30.0f));
            f19Var.d = (getMeasuredWidth() - pl.M(94.0f)) - this.K;
            f19Var.e = pl.M(30.0f);
            this.y = pl.M(13.0f);
            this.G = pl.M(10.0f);
            x();
            if (!z && this.f) {
                return;
            }
            this.f = true;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), pl.M(56.0f));
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.do8.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setMessageObject(u87 u87Var) {
        if (this.h != u87Var) {
            this.n = u87Var.K1;
            c4a c4aVar = this.s;
            int i = wtb.le;
            int w0 = wtb.w0(null, i, false);
            int w02 = wtb.w0(null, i, false);
            int i2 = wtb.oe;
            c4aVar.f(w0, w02, wtb.w0(null, i2, false), wtb.w0(null, i2, false), wtb.w0(null, wtb.ne, false));
            f19 f19Var = this.w;
            f19Var.a.setColor(-2497813);
            f19Var.b.setColor(-7944712);
            this.h = u87Var;
            this.f = false;
            requestLayout();
        }
        v();
    }

    @Override
    public final void updateColors() {
        try {
            c4a c4aVar = this.s;
            if (c4aVar != null && this.h != null) {
                int i = wtb.le;
                int w0 = wtb.w0(null, i, false);
                int w02 = wtb.w0(null, i, false);
                int i2 = wtb.oe;
                c4aVar.f(w0, w02, wtb.w0(null, i2, false), wtb.w0(null, i2, false), wtb.w0(null, wtb.ne, false));
                invalidate();
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    public final void v() {
        f19 f19Var = this.w;
        String T0 = this.h.T0();
        qe4.H(this.n);
        boolean exists = qe4.O(this.h.k, false, true).exists();
        int i = this.n;
        if (exists) {
            ns3.q(i).v(this);
            boolean H = MediaController.z().H(this.h);
            if (H && (!H || !MediaController.z().G())) {
                this.E = (byte) 1;
            } else {
                this.E = (byte) 0;
            }
            f19Var.a(0.0f);
        } else {
            ns3.q(i).a(T0, null, this);
            if (!qe4.H(this.n).U(T0)) {
                this.E = (byte) 2;
                f19Var.a(0.0f);
            } else {
                this.E = (byte) 3;
                Float s = dr5.z().s(T0);
                if (s != null) {
                    f19Var.a(s.floatValue());
                } else {
                    f19Var.a(0.0f);
                }
            }
        }
        x();
    }

    public final void x() {
        int i;
        TextPaint textPaint = this.r;
        u87 u87Var = this.h;
        if (u87Var == null) {
            return;
        }
        c4a c4aVar = this.s;
        if (!c4aVar.e) {
            c4aVar.g(u87Var.b0);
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
        String h0 = pl.h0(i, true, false);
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
    public final void m(long j, long j2) {
    }
}
