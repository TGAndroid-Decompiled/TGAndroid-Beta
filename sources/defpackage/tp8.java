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
public final class tp8 extends mg0 implements t5a, qs3, kvb {
    public int E;
    public int F;
    public boolean G;
    public StaticLayout H;
    public int I;
    public int J;
    public int K;
    public boolean e;
    public k97 f;
    public int h;
    public TextPaint n;
    public u5a r;
    public v29 s;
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
        k97 k97Var = this.f;
        if (k97Var == null) {
            return;
        }
        k97Var.b0 = f;
        MediaController.z().k0(this.f, f);
    }

    public final k97 getMessageObject() {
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
            w();
        }
        invalidate();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ss3.q(this.h).v(this);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.f != null) {
            if (!this.e) {
                requestLayout();
                return;
            }
            Point point = ul.q;
            int i = point.y;
            int i2 = point.x;
            if (getParent() instanceof View) {
                View view = (View) getParent();
                int measuredWidth = view.getMeasuredWidth();
                i = view.getMeasuredHeight();
                i2 = measuredWidth;
            }
            svb.q3.o((int) getY(), i2, i);
            j87 j87Var = svb.q3;
            int measuredWidth2 = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            if (j87Var != null) {
                j87Var.setBounds(0, 0, measuredWidth2, measuredHeight);
            }
            svb.q3.draw(canvas);
            if (this.f == null) {
                return;
            }
            canvas.save();
            byte b = this.y;
            if (b != 0 && b != 1) {
                canvas.translate(ul.M(12.0f) + this.w, this.x);
                v29 v29Var = this.s;
                float f = v29Var.e / 2;
                float f2 = v29Var.f / 2.0f;
                canvas.drawRect(0.0f, f - f2, v29Var.d, f2 + f, v29Var.a);
                float f3 = v29Var.e / 2;
                canvas.drawRect(0.0f, f3 - f2, v29Var.c * v29Var.d, f2 + f3, v29Var.b);
            } else {
                canvas.translate(this.w, this.x);
                this.r.b(canvas);
            }
            canvas.restore();
            byte b2 = this.y;
            this.n.setColor(-6182221);
            Drawable drawable = svb.U4[b2][this.G ? 1 : 0];
            int M = ul.M(36.0f);
            mg0.s(((M - drawable.getIntrinsicWidth()) / 2) + this.E, ((M - drawable.getIntrinsicHeight()) / 2) + this.F, drawable);
            drawable.draw(canvas);
            canvas.save();
            canvas.translate(this.I, ul.M(18.0f));
            this.H.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        v29 v29Var = this.s;
        if (this.f != null) {
            this.w = ul.M(54.0f);
            this.E = ul.M(10.0f);
            this.I = (getMeasuredWidth() - this.J) - ul.M(16.0f);
            this.r.h((getMeasuredWidth() - ul.M(70.0f)) - this.J, ul.M(30.0f));
            v29Var.d = (getMeasuredWidth() - ul.M(94.0f)) - this.J;
            v29Var.e = ul.M(30.0f);
            this.x = ul.M(13.0f);
            this.F = ul.M(10.0f);
            x();
            if (!z && this.e) {
                return;
            }
            this.e = true;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), ul.M(56.0f));
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tp8.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setMessageObject(k97 k97Var) {
        if (this.f != k97Var) {
            this.h = k97Var.K1;
            u5a u5aVar = this.r;
            int i = svb.le;
            int x0 = svb.x0(null, i, false);
            int x02 = svb.x0(null, i, false);
            int i2 = svb.oe;
            u5aVar.f(x0, x02, svb.x0(null, i2, false), svb.x0(null, i2, false), svb.x0(null, svb.ne, false));
            v29 v29Var = this.s;
            v29Var.a.setColor(-2497813);
            v29Var.b.setColor(-7944712);
            this.f = k97Var;
            this.e = false;
            requestLayout();
        }
        w();
    }

    @Override
    public final void updateColors() {
        try {
            u5a u5aVar = this.r;
            if (u5aVar != null && this.f != null) {
                int i = svb.le;
                int x0 = svb.x0(null, i, false);
                int x02 = svb.x0(null, i, false);
                int i2 = svb.oe;
                u5aVar.f(x0, x02, svb.x0(null, i2, false), svb.x0(null, i2, false), svb.x0(null, svb.ne, false));
                invalidate();
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    public final void w() {
        v29 v29Var = this.s;
        String T0 = this.f.T0();
        df4.H(this.h);
        boolean exists = df4.O(this.f.k, false, true).exists();
        int i = this.h;
        if (exists) {
            ss3.q(i).v(this);
            boolean H = MediaController.z().H(this.f);
            if (H && (!H || !MediaController.z().G())) {
                this.y = (byte) 1;
            } else {
                this.y = (byte) 0;
            }
            v29Var.a(0.0f);
        } else {
            ss3.q(i).a(T0, null, this);
            if (!df4.H(this.h).U(T0)) {
                this.y = (byte) 2;
                v29Var.a(0.0f);
            } else {
                this.y = (byte) 3;
                Float s = rr5.z().s(T0);
                if (s != null) {
                    v29Var.a(s.floatValue());
                } else {
                    v29Var.a(0.0f);
                }
            }
        }
        x();
    }

    public final void x() {
        int i;
        TextPaint textPaint = this.n;
        k97 k97Var = this.f;
        if (k97Var == null) {
            return;
        }
        u5a u5aVar = this.r;
        if (!u5aVar.e) {
            u5aVar.g(k97Var.b0);
        }
        if (!MediaController.z().H(this.f)) {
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
        String h0 = ul.h0(i, true, false);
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
