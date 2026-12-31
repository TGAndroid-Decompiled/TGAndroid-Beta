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
public final class fo8 extends bh0 implements q2a, js3, tue {
    public int H;
    public int I;
    public boolean J;
    public StaticLayout K;
    public int L;
    public int M;
    public int N;
    public boolean e;
    public z77 f;
    public int h;
    public TextPaint n;
    public r2a r;
    public x09 s;
    public int w;
    public int x;
    public byte y;

    @Override
    public final void G(boolean z) {
        t();
    }

    @Override
    public final void S(String str) {
        t();
    }

    @Override
    public final void g(float f) {
        z77 z77Var = this.f;
        if (z77Var == null) {
            return;
        }
        z77Var.b0 = f;
        MediaController.x().f0(this.f, f);
    }

    public final z77 getMessageObject() {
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
            t();
        }
        invalidate();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ls3.q(this.h).v(this);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.f != null) {
            if (!this.e) {
                requestLayout();
                return;
            }
            Point point = pm.q;
            int i = point.y;
            int i2 = point.x;
            if (getParent() instanceof View) {
                View view = (View) getParent();
                int measuredWidth = view.getMeasuredWidth();
                i = view.getMeasuredHeight();
                i2 = measuredWidth;
            }
            ave.k3.o((int) getY(), i2, i);
            c77 c77Var = ave.k3;
            int measuredWidth2 = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            if (c77Var != null) {
                c77Var.setBounds(0, 0, measuredWidth2, measuredHeight);
            }
            ave.k3.draw(canvas);
            if (this.f == null) {
                return;
            }
            canvas.save();
            byte b = this.y;
            if (b != 0 && b != 1) {
                canvas.translate(pm.M(12.0f) + this.w, this.x);
                x09 x09Var = this.s;
                float f = x09Var.e / 2;
                float f2 = x09Var.f / 2.0f;
                canvas.drawRect(0.0f, f - f2, x09Var.d, f2 + f, x09Var.a);
                float f3 = x09Var.e / 2;
                canvas.drawRect(0.0f, f3 - f2, x09Var.c * x09Var.d, f2 + f3, x09Var.b);
            } else {
                canvas.translate(this.w, this.x);
                this.r.b(canvas);
            }
            canvas.restore();
            byte b2 = this.y;
            this.n.setColor(-6182221);
            Drawable drawable = ave.O4[b2][this.J ? 1 : 0];
            int M = pm.M(36.0f);
            bh0.q(((M - drawable.getIntrinsicWidth()) / 2) + this.H, ((M - drawable.getIntrinsicHeight()) / 2) + this.I, drawable);
            drawable.draw(canvas);
            canvas.save();
            canvas.translate(this.L, pm.M(18.0f));
            this.K.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        x09 x09Var = this.s;
        if (this.f != null) {
            this.w = pm.M(54.0f);
            this.H = pm.M(10.0f);
            this.L = (getMeasuredWidth() - this.M) - pm.M(16.0f);
            this.r.h((getMeasuredWidth() - pm.M(70.0f)) - this.M, pm.M(30.0f));
            x09Var.d = (getMeasuredWidth() - pm.M(94.0f)) - this.M;
            x09Var.e = pm.M(30.0f);
            this.x = pm.M(13.0f);
            this.I = pm.M(10.0f);
            u();
            if (!z && this.e) {
                return;
            }
            this.e = true;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), pm.M(56.0f));
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fo8.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setMessageObject(z77 z77Var) {
        if (this.f != z77Var) {
            this.h = z77Var.K1;
            r2a r2aVar = this.r;
            int i = ave.fe;
            int v0 = ave.v0(null, i, false);
            int v02 = ave.v0(null, i, false);
            int i2 = ave.ie;
            r2aVar.f(v0, v02, ave.v0(null, i2, false), ave.v0(null, i2, false), ave.v0(null, ave.he, false));
            x09 x09Var = this.s;
            x09Var.a.setColor(-2497813);
            x09Var.b.setColor(-7944712);
            this.f = z77Var;
            this.e = false;
            requestLayout();
        }
        t();
    }

    public final void t() {
        x09 x09Var = this.s;
        String W0 = this.f.W0();
        le4.I(this.h);
        boolean exists = le4.P(this.f.k, false, true).exists();
        int i = this.h;
        if (exists) {
            ls3.q(i).v(this);
            boolean H = MediaController.x().H(this.f);
            if (H && (!H || !MediaController.x().G())) {
                this.y = (byte) 1;
            } else {
                this.y = (byte) 0;
            }
            x09Var.a(0.0f);
        } else {
            ls3.q(i).a(W0, null, this);
            if (!le4.I(this.h).V(W0)) {
                this.y = (byte) 2;
                x09Var.a(0.0f);
            } else {
                this.y = (byte) 3;
                Float s = sq5.z().s(W0);
                if (s != null) {
                    x09Var.a(s.floatValue());
                } else {
                    x09Var.a(0.0f);
                }
            }
        }
        u();
    }

    public final void u() {
        int i;
        TextPaint textPaint = this.n;
        z77 z77Var = this.f;
        if (z77Var == null) {
            return;
        }
        r2a r2aVar = this.r;
        if (!r2aVar.e) {
            r2aVar.g(z77Var.b0);
        }
        if (!MediaController.x().H(this.f)) {
            int i2 = 0;
            while (true) {
                if (i2 < this.f.I0().attributes.size()) {
                    jvb jvbVar = this.f.I0().attributes.get(i2);
                    if (jvbVar instanceof TLRPC.TL_documentAttributeAudio) {
                        i = (int) jvbVar.duration;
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
        String h0 = pm.h0(i, true, false);
        this.M = (int) Math.ceil(textPaint.measureText(h0));
        this.K = new StaticLayout(h0, textPaint, this.M, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        invalidate();
    }

    @Override
    public final void updateColors() {
        try {
            r2a r2aVar = this.r;
            if (r2aVar != null && this.f != null) {
                int i = ave.fe;
                int v0 = ave.v0(null, i, false);
                int v02 = ave.v0(null, i, false);
                int i2 = ave.ie;
                r2aVar.f(v0, v02, ave.v0(null, i2, false), ave.v0(null, i2, false), ave.v0(null, ave.he, false));
                invalidate();
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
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
