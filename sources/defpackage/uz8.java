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
public final class uz8 extends ai0 implements rga, ax3, hrd {
    public int H;
    public int I;
    public boolean J;
    public StaticLayout K;
    public int L;
    public int M;
    public int N;
    public boolean e;
    public vh7 f;
    public int h;
    public TextPaint n;
    public sga r;
    public jd9 s;
    public int w;
    public int x;
    public byte y;

    @Override
    public final void F(boolean z) {
        r();
    }

    @Override
    public final void S(String str) {
        r();
    }

    @Override
    public final void Y(float f) {
        vh7 vh7Var = this.f;
        if (vh7Var == null) {
            return;
        }
        vh7Var.b0 = f;
        MediaController.x().f0(this.f, f);
    }

    public final vh7 getMessageObject() {
        return this.f;
    }

    @Override
    public int getObserverTag() {
        return this.N;
    }

    @Override
    public final void i(long j, long j2) {
        this.s.a(Math.min(1.0f, ((float) j) / ((float) j2)));
        if (this.y != 3) {
            r();
        }
        invalidate();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        cx3.q(this.h).v(this);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.f != null) {
            if (!this.e) {
                requestLayout();
                return;
            }
            Point point = an.q;
            int i = point.y;
            int i2 = point.x;
            if (getParent() instanceof View) {
                View view = (View) getParent();
                int measuredWidth = view.getMeasuredWidth();
                i = view.getMeasuredHeight();
                i2 = measuredWidth;
            }
            ord.k3.o((int) getY(), i2, i);
            vg7 vg7Var = ord.k3;
            int measuredWidth2 = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            if (vg7Var != null) {
                vg7Var.setBounds(0, 0, measuredWidth2, measuredHeight);
            }
            ord.k3.draw(canvas);
            if (this.f == null) {
                return;
            }
            canvas.save();
            byte b = this.y;
            if (b != 0 && b != 1) {
                canvas.translate(an.M(12.0f) + this.w, this.x);
                jd9 jd9Var = this.s;
                float f = jd9Var.e / 2;
                float f2 = jd9Var.f / 2.0f;
                canvas.drawRect(0.0f, f - f2, jd9Var.d, f2 + f, jd9Var.a);
                float f3 = jd9Var.e / 2;
                canvas.drawRect(0.0f, f3 - f2, jd9Var.c * jd9Var.d, f2 + f3, jd9Var.b);
            } else {
                canvas.translate(this.w, this.x);
                this.r.b(canvas);
            }
            canvas.restore();
            byte b2 = this.y;
            this.n.setColor(-6182221);
            Drawable drawable = ord.O4[b2][this.J ? 1 : 0];
            int M = an.M(36.0f);
            ai0.o(((M - drawable.getIntrinsicWidth()) / 2) + this.H, ((M - drawable.getIntrinsicHeight()) / 2) + this.I, drawable);
            drawable.draw(canvas);
            canvas.save();
            canvas.translate(this.L, an.M(18.0f));
            this.K.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        jd9 jd9Var = this.s;
        if (this.f != null) {
            this.w = an.M(54.0f);
            this.H = an.M(10.0f);
            this.L = (getMeasuredWidth() - this.M) - an.M(16.0f);
            this.r.h((getMeasuredWidth() - an.M(70.0f)) - this.M, an.M(30.0f));
            jd9Var.d = (getMeasuredWidth() - an.M(94.0f)) - this.M;
            jd9Var.e = an.M(30.0f);
            this.x = an.M(13.0f);
            this.I = an.M(10.0f);
            s();
            if (!z && this.e) {
                return;
            }
            this.e = true;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), an.M(56.0f));
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uz8.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void r() {
        jd9 jd9Var = this.s;
        String W0 = this.f.W0();
        hk4.I(this.h);
        boolean exists = hk4.P(this.f.k, false, true).exists();
        int i = this.h;
        if (exists) {
            cx3.q(i).v(this);
            boolean H = MediaController.x().H(this.f);
            if (H && (!H || !MediaController.x().G())) {
                this.y = (byte) 1;
            } else {
                this.y = (byte) 0;
            }
            jd9Var.a(0.0f);
        } else {
            cx3.q(i).a(W0, null, this);
            if (!hk4.I(this.h).V(W0)) {
                this.y = (byte) 2;
                jd9Var.a(0.0f);
            } else {
                this.y = (byte) 3;
                Float s = nz5.z().s(W0);
                if (s != null) {
                    jd9Var.a(s.floatValue());
                } else {
                    jd9Var.a(0.0f);
                }
            }
        }
        s();
    }

    public final void s() {
        int i;
        TextPaint textPaint = this.n;
        vh7 vh7Var = this.f;
        if (vh7Var == null) {
            return;
        }
        sga sgaVar = this.r;
        if (!sgaVar.e) {
            sgaVar.g(vh7Var.b0);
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
        String h0 = an.h0(i, true, false);
        this.M = (int) Math.ceil(textPaint.measureText(h0));
        this.K = new StaticLayout(h0, textPaint, this.M, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        invalidate();
    }

    public void setMessageObject(vh7 vh7Var) {
        if (this.f != vh7Var) {
            this.h = vh7Var.K1;
            sga sgaVar = this.r;
            int i = ord.fe;
            int v0 = ord.v0(null, i, false);
            int v02 = ord.v0(null, i, false);
            int i2 = ord.ie;
            sgaVar.f(v0, v02, ord.v0(null, i2, false), ord.v0(null, i2, false), ord.v0(null, ord.he, false));
            jd9 jd9Var = this.s;
            jd9Var.a.setColor(-2497813);
            jd9Var.b.setColor(-7944712);
            this.f = vh7Var;
            this.e = false;
            requestLayout();
        }
        r();
    }

    @Override
    public final void updateColors() {
        try {
            sga sgaVar = this.r;
            if (sgaVar != null && this.f != null) {
                int i = ord.fe;
                int v0 = ord.v0(null, i, false);
                int v02 = ord.v0(null, i, false);
                int i2 = ord.ie;
                sgaVar.f(v0, v02, ord.v0(null, i2, false), ord.v0(null, i2, false), ord.v0(null, ord.he, false));
                invalidate();
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void H0(float f) {
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void n(long j, long j2) {
    }
}
