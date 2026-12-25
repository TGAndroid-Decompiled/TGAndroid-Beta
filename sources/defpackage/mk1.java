package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class mk1 extends FrameLayout implements w6c {
    public q4b a;
    public t3c b;
    public pn c;
    public z6c d;
    public boolean e;
    public int f;

    public final void a(int i, int i2, boolean z) {
        tp7 tp7Var;
        sp7 sp7Var = null;
        if (i2 < 0) {
            b(null);
        } else if (i2 < 7) {
            this.f = d7c.u0(d7c.l8[i2], this.d);
        } else {
            cq7 w1 = cq7.w1(i);
            if (z) {
                tp7Var = w1.K3;
            } else {
                tp7Var = w1.L3;
            }
            if (tp7Var != null) {
                sp7Var = tp7Var.d(i2);
            }
            b(sp7Var);
        }
        invalidate();
    }

    public final void b(sp7 sp7Var) {
        z6c z6cVar = this.d;
        if (sp7Var == null) {
            int i = d7c.m8;
            if (cn.B(d7c.u0(i, z6cVar)) > 0.8f) {
                this.f = d7c.u0(d7c.h6, z6cVar);
                return;
            } else if (cn.B(d7c.u0(i, z6cVar)) < 0.2f) {
                this.f = d7c.q1(0.5f, d7c.u0(d7c.u8, z6cVar));
                return;
            } else {
                this.f = d7c.s(d7c.u0(d7c.X5, z6cVar), d7c.q1(0.7f, ck8.H0(d7c.u0(i, z6cVar))));
                return;
            }
        }
        this.f = sp7Var.e(0, z6cVar);
    }

    public final void c(long j, boolean z, boolean z2) {
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        pn pnVar = this.c;
        if (i == 0) {
            pnVar.g(null, z2);
            if (this.b == null) {
                this.b = new t3c(uo6.M0(2131752236, null), 16.0f, null);
            }
        } else {
            pnVar.j(j, z2);
            this.b = null;
        }
        pnVar.m(z, z2);
    }

    public final void d(TLRPC.Document document) {
        pn pnVar = this.c;
        if (document == null) {
            pnVar.g(null, false);
            if (this.b == null) {
                this.b = new t3c(uo6.M0(2131752236, null), 16.0f, null);
            }
        } else {
            pnVar.i(document, false);
            this.b = null;
        }
        pnVar.m(false, false);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        Paint paint;
        float M;
        int i;
        z6c z6cVar = this.d;
        super.dispatchDraw(canvas);
        f();
        pn pnVar = this.c;
        pnVar.k(Integer.valueOf(this.f));
        t3c t3cVar = this.b;
        if (t3cVar != null) {
            canvas2 = canvas;
            t3cVar.c((getMeasuredWidth() - this.b.j()) - cn.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, d7c.u0(d7c.k6, z6cVar), canvas2);
        } else {
            canvas2 = canvas;
            pnVar.draw(canvas2);
        }
        if (this.e) {
            if (z6cVar != null) {
                paint = z6cVar.c("paintDivider");
            } else {
                paint = d7c.h0;
            }
            Paint paint2 = paint;
            if (paint2 != null) {
                if (uo6.a0) {
                    M = 0.0f;
                } else {
                    M = cn.M(23.0f);
                }
                float f = M;
                float measuredHeight = getMeasuredHeight() - 1;
                int measuredWidth = getMeasuredWidth();
                if (uo6.a0) {
                    i = cn.M(23.0f);
                } else {
                    i = 0;
                }
                canvas2.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, paint2);
            }
        }
    }

    public final void e(int i) {
        q4b q4bVar = this.a;
        if (i <= 0) {
            q4bVar.i(null);
            return;
        }
        q4bVar.i(new ud(i, this.d, getContext(), false));
        q4bVar.setDrawablePadding(cn.M(6.0f));
    }

    public final void f() {
        pn pnVar = this.c;
        pnVar.setBounds((getWidth() - pnVar.s) - cn.M(21.0f), (getHeight() - pnVar.s) / 2, getWidth() - cn.M(21.0f), (getHeight() + pnVar.s) / 2);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.c.a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c.b();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(50.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        q4b q4bVar = this.a;
        if (q4bVar != null) {
            q4bVar.setTextColor(d7c.u0(d7c.A6, this.d));
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
