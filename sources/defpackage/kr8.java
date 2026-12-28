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
public final class kr8 extends hh0 implements w6a, yt3, tie {
    public int H;
    public int I;
    public boolean J;
    public StaticLayout K;
    public int L;
    public int M;
    public int N;
    public boolean e;
    public xa7 f;
    public int h;
    public TextPaint n;
    public x6a r;
    public m49 s;
    public int w;
    public int x;
    public byte y;

    @Override
    public final void H(boolean z) {
        u();
    }

    @Override
    public final void T(String str) {
        u();
    }

    @Override
    public final void g(float f) {
        xa7 xa7Var = this.f;
        if (xa7Var == null) {
            return;
        }
        xa7Var.b0 = f;
        MediaController.x().f0(this.f, f);
    }

    public final xa7 getMessageObject() {
        return this.f;
    }

    @Override
    public int getObserverTag() {
        return this.N;
    }

    @Override
    public final void j(long j, long j2) {
        this.s.a(Math.min(1.0f, ((float) j) / ((float) j2)));
        if (this.y != 3) {
            u();
        }
        invalidate();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        au3.q(this.h).v(this);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.f != null) {
            if (!this.e) {
                requestLayout();
                return;
            }
            Point point = nm.q;
            int i = point.y;
            int i2 = point.x;
            if (getParent() instanceof View) {
                View view = (View) getParent();
                int measuredWidth = view.getMeasuredWidth();
                i = view.getMeasuredHeight();
                i2 = measuredWidth;
            }
            aje.k3.o((int) getY(), i2, i);
            x97 x97Var = aje.k3;
            int measuredWidth2 = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            if (x97Var != null) {
                x97Var.setBounds(0, 0, measuredWidth2, measuredHeight);
            }
            aje.k3.draw(canvas);
            if (this.f == null) {
                return;
            }
            canvas.save();
            byte b = this.y;
            if (b != 0 && b != 1) {
                canvas.translate(nm.M(12.0f) + this.w, this.x);
                m49 m49Var = this.s;
                float f = m49Var.e / 2;
                float f2 = m49Var.f / 2.0f;
                canvas.drawRect(0.0f, f - f2, m49Var.d, f2 + f, m49Var.a);
                float f3 = m49Var.e / 2;
                canvas.drawRect(0.0f, f3 - f2, m49Var.c * m49Var.d, f2 + f3, m49Var.b);
            } else {
                canvas.translate(this.w, this.x);
                this.r.b(canvas);
            }
            canvas.restore();
            byte b2 = this.y;
            this.n.setColor(-6182221);
            Drawable drawable = aje.O4[b2][this.J ? 1 : 0];
            int M = nm.M(36.0f);
            hh0.r(((M - drawable.getIntrinsicWidth()) / 2) + this.H, ((M - drawable.getIntrinsicHeight()) / 2) + this.I, drawable);
            drawable.draw(canvas);
            canvas.save();
            canvas.translate(this.L, nm.M(18.0f));
            this.K.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        m49 m49Var = this.s;
        if (this.f != null) {
            this.w = nm.M(54.0f);
            this.H = nm.M(10.0f);
            this.L = (getMeasuredWidth() - this.M) - nm.M(16.0f);
            this.r.h((getMeasuredWidth() - nm.M(70.0f)) - this.M, nm.M(30.0f));
            m49Var.d = (getMeasuredWidth() - nm.M(94.0f)) - this.M;
            m49Var.e = nm.M(30.0f);
            this.x = nm.M(13.0f);
            this.I = nm.M(10.0f);
            v();
            if (!z && this.e) {
                return;
            }
            this.e = true;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), nm.M(56.0f));
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kr8.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setMessageObject(xa7 xa7Var) {
        if (this.f != xa7Var) {
            this.h = xa7Var.K1;
            x6a x6aVar = this.r;
            int i = aje.fe;
            int v0 = aje.v0(null, i, false);
            int v02 = aje.v0(null, i, false);
            int i2 = aje.ie;
            x6aVar.f(v0, v02, aje.v0(null, i2, false), aje.v0(null, i2, false), aje.v0(null, aje.he, false));
            m49 m49Var = this.s;
            m49Var.a.setColor(-2497813);
            m49Var.b.setColor(-7944712);
            this.f = xa7Var;
            this.e = false;
            requestLayout();
        }
        u();
    }

    public final void u() {
        m49 m49Var = this.s;
        String W0 = this.f.W0();
        og4.I(this.h);
        boolean exists = og4.P(this.f.k, false, true).exists();
        int i = this.h;
        if (exists) {
            au3.q(i).v(this);
            boolean H = MediaController.x().H(this.f);
            if (H && (!H || !MediaController.x().G())) {
                this.y = (byte) 1;
            } else {
                this.y = (byte) 0;
            }
            m49Var.a(0.0f);
        } else {
            au3.q(i).a(W0, null, this);
            if (!og4.I(this.h).V(W0)) {
                this.y = (byte) 2;
                m49Var.a(0.0f);
            } else {
                this.y = (byte) 3;
                Float s = xt5.z().s(W0);
                if (s != null) {
                    m49Var.a(s.floatValue());
                } else {
                    m49Var.a(0.0f);
                }
            }
        }
        v();
    }

    @Override
    public final void updateColors() {
        try {
            x6a x6aVar = this.r;
            if (x6aVar != null && this.f != null) {
                int i = aje.fe;
                int v0 = aje.v0(null, i, false);
                int v02 = aje.v0(null, i, false);
                int i2 = aje.ie;
                x6aVar.f(v0, v02, aje.v0(null, i2, false), aje.v0(null, i2, false), aje.v0(null, aje.he, false));
                invalidate();
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    public final void v() {
        int i;
        TextPaint textPaint = this.n;
        xa7 xa7Var = this.f;
        if (xa7Var == null) {
            return;
        }
        x6a x6aVar = this.r;
        if (!x6aVar.e) {
            x6aVar.g(xa7Var.b0);
        }
        if (!MediaController.x().H(this.f)) {
            int i2 = 0;
            while (true) {
                if (i2 < this.f.I0().attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute = this.f.I0().attributes.get(i2);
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
            i = this.f.i0;
        }
        String h0 = nm.h0(i, true, false);
        this.M = (int) Math.ceil(textPaint.measureText(h0));
        this.K = new StaticLayout(h0, textPaint, this.M, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void i(float f) {
    }

    @Override
    public final void n(long j, long j2) {
    }
}
