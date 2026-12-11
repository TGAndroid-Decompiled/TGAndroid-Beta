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
public final class oq8 extends rg0 implements h6a, ss3, bwb {
    public int E;
    public int F;
    public boolean G;
    public StaticLayout H;
    public int I;
    public int J;
    public int K;
    public boolean e;
    public ca7 f;
    public int h;
    public TextPaint n;
    public i6a r;
    public v39 s;
    public int w;
    public int x;
    public byte y;

    @Override
    public final void C(boolean z) {
        v();
    }

    @Override
    public final void O(String str) {
        v();
    }

    @Override
    public final void f(float f) {
        ca7 ca7Var = this.f;
        if (ca7Var == null) {
            return;
        }
        ca7Var.b0 = f;
        MediaController.y().g0(this.f, f);
    }

    public final ca7 getMessageObject() {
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
            v();
        }
        invalidate();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        us3.q(this.h).v(this);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.f != null) {
            if (!this.e) {
                requestLayout();
                return;
            }
            Point point = am.q;
            int i = point.y;
            int i2 = point.x;
            if (getParent() instanceof View) {
                View view = (View) getParent();
                int measuredWidth = view.getMeasuredWidth();
                i = view.getMeasuredHeight();
                i2 = measuredWidth;
            }
            jwb.q3.o((int) getY(), i2, i);
            b97 b97Var = jwb.q3;
            int measuredWidth2 = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            if (b97Var != null) {
                b97Var.setBounds(0, 0, measuredWidth2, measuredHeight);
            }
            jwb.q3.draw(canvas);
            if (this.f == null) {
                return;
            }
            canvas.save();
            byte b = this.y;
            if (b != 0 && b != 1) {
                canvas.translate(am.M(12.0f) + this.w, this.x);
                v39 v39Var = this.s;
                float f = v39Var.e / 2;
                float f2 = v39Var.f / 2.0f;
                canvas.drawRect(0.0f, f - f2, v39Var.d, f2 + f, v39Var.a);
                float f3 = v39Var.e / 2;
                canvas.drawRect(0.0f, f3 - f2, v39Var.c * v39Var.d, f2 + f3, v39Var.b);
            } else {
                canvas.translate(this.w, this.x);
                this.r.b(canvas);
            }
            canvas.restore();
            byte b2 = this.y;
            this.n.setColor(-6182221);
            Drawable drawable = jwb.U4[b2][this.G ? 1 : 0];
            int M = am.M(36.0f);
            rg0.s(((M - drawable.getIntrinsicWidth()) / 2) + this.E, ((M - drawable.getIntrinsicHeight()) / 2) + this.F, drawable);
            drawable.draw(canvas);
            canvas.save();
            canvas.translate(this.I, am.M(18.0f));
            this.H.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        v39 v39Var = this.s;
        if (this.f != null) {
            this.w = am.M(54.0f);
            this.E = am.M(10.0f);
            this.I = (getMeasuredWidth() - this.J) - am.M(16.0f);
            this.r.h((getMeasuredWidth() - am.M(70.0f)) - this.J, am.M(30.0f));
            v39Var.d = (getMeasuredWidth() - am.M(94.0f)) - this.J;
            v39Var.e = am.M(30.0f);
            this.x = am.M(13.0f);
            this.F = am.M(10.0f);
            w();
            if (!z && this.e) {
                return;
            }
            this.e = true;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), am.M(56.0f));
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oq8.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setMessageObject(ca7 ca7Var) {
        if (this.f != ca7Var) {
            this.h = ca7Var.K1;
            i6a i6aVar = this.r;
            int i = jwb.le;
            int x0 = jwb.x0(null, i, false);
            int x02 = jwb.x0(null, i, false);
            int i2 = jwb.oe;
            i6aVar.f(x0, x02, jwb.x0(null, i2, false), jwb.x0(null, i2, false), jwb.x0(null, jwb.ne, false));
            v39 v39Var = this.s;
            v39Var.a.setColor(-2497813);
            v39Var.b.setColor(-7944712);
            this.f = ca7Var;
            this.e = false;
            requestLayout();
        }
        v();
    }

    @Override
    public final void updateColors() {
        try {
            i6a i6aVar = this.r;
            if (i6aVar != null && this.f != null) {
                int i = jwb.le;
                int x0 = jwb.x0(null, i, false);
                int x02 = jwb.x0(null, i, false);
                int i2 = jwb.oe;
                i6aVar.f(x0, x02, jwb.x0(null, i2, false), jwb.x0(null, i2, false), jwb.x0(null, jwb.ne, false));
                invalidate();
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    public final void v() {
        v39 v39Var = this.s;
        String T0 = this.f.T0();
        gf4.H(this.h);
        boolean exists = gf4.O(this.f.k, false, true).exists();
        int i = this.h;
        if (exists) {
            us3.q(i).v(this);
            boolean I = MediaController.y().I(this.f);
            if (I && (!I || !MediaController.y().H())) {
                this.y = (byte) 1;
            } else {
                this.y = (byte) 0;
            }
            v39Var.a(0.0f);
        } else {
            us3.q(i).a(T0, null, this);
            if (!gf4.H(this.h).U(T0)) {
                this.y = (byte) 2;
                v39Var.a(0.0f);
            } else {
                this.y = (byte) 3;
                Float s = us5.z().s(T0);
                if (s != null) {
                    v39Var.a(s.floatValue());
                } else {
                    v39Var.a(0.0f);
                }
            }
        }
        w();
    }

    public final void w() {
        int i;
        TextPaint textPaint = this.n;
        ca7 ca7Var = this.f;
        if (ca7Var == null) {
            return;
        }
        i6a i6aVar = this.r;
        if (!i6aVar.e) {
            i6aVar.g(ca7Var.b0);
        }
        if (!MediaController.y().I(this.f)) {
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
        String h0 = am.h0(i, true, false);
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
