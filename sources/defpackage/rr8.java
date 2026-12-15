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
public final class rr8 extends rg0 implements o7a, it3, vxb {
    public int E;
    public int F;
    public boolean G;
    public StaticLayout H;
    public int I;
    public int J;
    public int K;
    public boolean e;
    public ab7 f;
    public int h;
    public TextPaint n;
    public p7a r;
    public a59 s;
    public int w;
    public int x;
    public byte y;

    @Override
    public final void C(boolean z) {
        w();
    }

    @Override
    public final void O(String str) {
        w();
    }

    @Override
    public final void f(float f) {
        ab7 ab7Var = this.f;
        if (ab7Var == null) {
            return;
        }
        ab7Var.b0 = f;
        MediaController.y().f0(this.f, f);
    }

    public final ab7 getMessageObject() {
        return this.f;
    }

    @Override
    public int getObserverTag() {
        return this.K;
    }

    @Override
    public final void i(long j, long j2) {
        this.s.a(Math.min(1.0f, ((float) j) / ((float) j2)));
        if (this.y != 3) {
            w();
        }
        invalidate();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        kt3.q(this.h).v(this);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.f != null) {
            if (!this.e) {
                requestLayout();
                return;
            }
            Point point = bm.q;
            int i = point.y;
            int i2 = point.x;
            if (getParent() instanceof View) {
                View view = (View) getParent();
                int measuredWidth = view.getMeasuredWidth();
                i = view.getMeasuredHeight();
                i2 = measuredWidth;
            }
            cyb.k3.p((int) getY(), i2, i);
            z97 z97Var = cyb.k3;
            int measuredWidth2 = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            if (z97Var != null) {
                z97Var.setBounds(0, 0, measuredWidth2, measuredHeight);
            }
            cyb.k3.draw(canvas);
            if (this.f == null) {
                return;
            }
            canvas.save();
            byte b = this.y;
            if (b != 0 && b != 1) {
                canvas.translate(bm.M(12.0f) + this.w, this.x);
                a59 a59Var = this.s;
                float f = a59Var.e / 2;
                float f2 = a59Var.f / 2.0f;
                canvas.drawRect(0.0f, f - f2, a59Var.d, f2 + f, a59Var.a);
                float f3 = a59Var.e / 2;
                canvas.drawRect(0.0f, f3 - f2, a59Var.c * a59Var.d, f2 + f3, a59Var.b);
            } else {
                canvas.translate(this.w, this.x);
                this.r.b(canvas);
            }
            canvas.restore();
            byte b2 = this.y;
            this.n.setColor(-6182221);
            Drawable drawable = cyb.O4[b2][this.G ? 1 : 0];
            int M = bm.M(36.0f);
            rg0.r(((M - drawable.getIntrinsicWidth()) / 2) + this.E, ((M - drawable.getIntrinsicHeight()) / 2) + this.F, drawable);
            drawable.draw(canvas);
            canvas.save();
            canvas.translate(this.I, bm.M(18.0f));
            this.H.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        a59 a59Var = this.s;
        if (this.f != null) {
            this.w = bm.M(54.0f);
            this.E = bm.M(10.0f);
            this.I = (getMeasuredWidth() - this.J) - bm.M(16.0f);
            this.r.h((getMeasuredWidth() - bm.M(70.0f)) - this.J, bm.M(30.0f));
            a59Var.d = (getMeasuredWidth() - bm.M(94.0f)) - this.J;
            a59Var.e = bm.M(30.0f);
            this.x = bm.M(13.0f);
            this.F = bm.M(10.0f);
            y();
            if (!z && this.e) {
                return;
            }
            this.e = true;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), bm.M(56.0f));
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rr8.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setMessageObject(ab7 ab7Var) {
        if (this.f != ab7Var) {
            this.h = ab7Var.K1;
            p7a p7aVar = this.r;
            int i = cyb.fe;
            int v0 = cyb.v0(null, i, false);
            int v02 = cyb.v0(null, i, false);
            int i2 = cyb.ie;
            p7aVar.f(v0, v02, cyb.v0(null, i2, false), cyb.v0(null, i2, false), cyb.v0(null, cyb.he, false));
            a59 a59Var = this.s;
            a59Var.a.setColor(-2497813);
            a59Var.b.setColor(-7944712);
            this.f = ab7Var;
            this.e = false;
            requestLayout();
        }
        w();
    }

    @Override
    public final void updateColors() {
        try {
            p7a p7aVar = this.r;
            if (p7aVar != null && this.f != null) {
                int i = cyb.fe;
                int v0 = cyb.v0(null, i, false);
                int v02 = cyb.v0(null, i, false);
                int i2 = cyb.ie;
                p7aVar.f(v0, v02, cyb.v0(null, i2, false), cyb.v0(null, i2, false), cyb.v0(null, cyb.he, false));
                invalidate();
            }
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    public final void w() {
        a59 a59Var = this.s;
        String T0 = this.f.T0();
        wf4.H(this.h);
        boolean exists = wf4.O(this.f.k, false, true).exists();
        int i = this.h;
        if (exists) {
            kt3.q(i).v(this);
            boolean H = MediaController.y().H(this.f);
            if (H && (!H || !MediaController.y().G())) {
                this.y = (byte) 1;
            } else {
                this.y = (byte) 0;
            }
            a59Var.a(0.0f);
        } else {
            kt3.q(i).a(T0, null, this);
            if (!wf4.H(this.h).U(T0)) {
                this.y = (byte) 2;
                a59Var.a(0.0f);
            } else {
                this.y = (byte) 3;
                Float s = rt5.z().s(T0);
                if (s != null) {
                    a59Var.a(s.floatValue());
                } else {
                    a59Var.a(0.0f);
                }
            }
        }
        y();
    }

    public final void y() {
        int i;
        TextPaint textPaint = this.n;
        ab7 ab7Var = this.f;
        if (ab7Var == null) {
            return;
        }
        p7a p7aVar = this.r;
        if (!p7aVar.e) {
            p7aVar.g(ab7Var.b0);
        }
        if (!MediaController.y().H(this.f)) {
            int i2 = 0;
            while (true) {
                if (i2 < this.f.F0().attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute = this.f.F0().attributes.get(i2);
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
        String h0 = bm.h0(i, true, false);
        this.J = (int) Math.ceil(textPaint.measureText(h0));
        this.H = new StaticLayout(h0, textPaint, this.J, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void h(float f) {
    }

    @Override
    public final void m(long j, long j2) {
    }
}
