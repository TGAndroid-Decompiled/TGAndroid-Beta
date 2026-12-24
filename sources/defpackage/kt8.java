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
public final class kt8 extends rg0 implements m9a, mt3, h0c {
    public int E;
    public int F;
    public boolean G;
    public StaticLayout H;
    public int I;
    public int J;
    public int K;
    public boolean e;
    public fc7 f;
    public int h;
    public TextPaint n;
    public n9a r;
    public x69 s;
    public int w;
    public int x;
    public byte y;

    @Override
    public final void C(boolean z) {
        u();
    }

    @Override
    public final void N(String str) {
        u();
    }

    @Override
    public final void c(float f) {
        fc7 fc7Var = this.f;
        if (fc7Var == null) {
            return;
        }
        fc7Var.b0 = f;
        MediaController.y().f0(this.f, f);
    }

    public final fc7 getMessageObject() {
        return this.f;
    }

    @Override
    public int getObserverTag() {
        return this.K;
    }

    @Override
    public final void h(long j, long j2) {
        this.s.a(Math.min(1.0f, ((float) j) / ((float) j2)));
        if (this.y != 3) {
            u();
        }
        invalidate();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ot3.q(this.h).v(this);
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
            p0c.k3.o((int) getY(), i2, i);
            eb7 eb7Var = p0c.k3;
            int measuredWidth2 = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            if (eb7Var != null) {
                eb7Var.setBounds(0, 0, measuredWidth2, measuredHeight);
            }
            p0c.k3.draw(canvas);
            if (this.f == null) {
                return;
            }
            canvas.save();
            byte b = this.y;
            if (b != 0 && b != 1) {
                canvas.translate(bm.M(12.0f) + this.w, this.x);
                x69 x69Var = this.s;
                float f = x69Var.e / 2;
                float f2 = x69Var.f / 2.0f;
                canvas.drawRect(0.0f, f - f2, x69Var.d, f2 + f, x69Var.a);
                float f3 = x69Var.e / 2;
                canvas.drawRect(0.0f, f3 - f2, x69Var.c * x69Var.d, f2 + f3, x69Var.b);
            } else {
                canvas.translate(this.w, this.x);
                this.r.b(canvas);
            }
            canvas.restore();
            byte b2 = this.y;
            this.n.setColor(-6182221);
            Drawable drawable = p0c.O4[b2][this.G ? 1 : 0];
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
        x69 x69Var = this.s;
        if (this.f != null) {
            this.w = bm.M(54.0f);
            this.E = bm.M(10.0f);
            this.I = (getMeasuredWidth() - this.J) - bm.M(16.0f);
            this.r.h((getMeasuredWidth() - bm.M(70.0f)) - this.J, bm.M(30.0f));
            x69Var.d = (getMeasuredWidth() - bm.M(94.0f)) - this.J;
            x69Var.e = bm.M(30.0f);
            this.x = bm.M(13.0f);
            this.F = bm.M(10.0f);
            v();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kt8.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setMessageObject(fc7 fc7Var) {
        if (this.f != fc7Var) {
            this.h = fc7Var.K1;
            n9a n9aVar = this.r;
            int i = p0c.fe;
            int v0 = p0c.v0(null, i, false);
            int v02 = p0c.v0(null, i, false);
            int i2 = p0c.ie;
            n9aVar.f(v0, v02, p0c.v0(null, i2, false), p0c.v0(null, i2, false), p0c.v0(null, p0c.he, false));
            x69 x69Var = this.s;
            x69Var.a.setColor(-2497813);
            x69Var.b.setColor(-7944712);
            this.f = fc7Var;
            this.e = false;
            requestLayout();
        }
        u();
    }

    public final void u() {
        x69 x69Var = this.s;
        String W0 = this.f.W0();
        uf4.I(this.h);
        boolean exists = uf4.P(this.f.k, false, true).exists();
        int i = this.h;
        if (exists) {
            ot3.q(i).v(this);
            boolean H = MediaController.y().H(this.f);
            if (H && (!H || !MediaController.y().G())) {
                this.y = (byte) 1;
            } else {
                this.y = (byte) 0;
            }
            x69Var.a(0.0f);
        } else {
            ot3.q(i).a(W0, null, this);
            if (!uf4.I(this.h).V(W0)) {
                this.y = (byte) 2;
                x69Var.a(0.0f);
            } else {
                this.y = (byte) 3;
                Float s = fu5.z().s(W0);
                if (s != null) {
                    x69Var.a(s.floatValue());
                } else {
                    x69Var.a(0.0f);
                }
            }
        }
        v();
    }

    @Override
    public final void updateColors() {
        try {
            n9a n9aVar = this.r;
            if (n9aVar != null && this.f != null) {
                int i = p0c.fe;
                int v0 = p0c.v0(null, i, false);
                int v02 = p0c.v0(null, i, false);
                int i2 = p0c.ie;
                n9aVar.f(v0, v02, p0c.v0(null, i2, false), p0c.v0(null, i2, false), p0c.v0(null, p0c.he, false));
                invalidate();
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public final void v() {
        int i;
        TextPaint textPaint = this.n;
        fc7 fc7Var = this.f;
        if (fc7Var == null) {
            return;
        }
        n9a n9aVar = this.r;
        if (!n9aVar.e) {
            n9aVar.g(fc7Var.b0);
        }
        if (!MediaController.y().H(this.f)) {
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
        String h0 = bm.h0(i, true, false);
        this.J = (int) Math.ceil(textPaint.measureText(h0));
        this.H = new StaticLayout(h0, textPaint, this.J, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void g(float f) {
    }

    @Override
    public final void m(long j, long j2) {
    }
}
