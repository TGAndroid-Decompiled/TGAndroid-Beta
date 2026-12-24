package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class ok1 extends FrameLayout implements e8c {
    public p5b a;
    public z4c b;
    public pn c;
    public h8c d;
    public boolean e;
    public int f;

    public final void a(int i, int i2, boolean z) {
        gq7 gq7Var;
        fq7 fq7Var = null;
        if (i2 < 0) {
            b(null);
        } else if (i2 < 7) {
            this.f = l8c.u0(l8c.l8[i2], this.d);
        } else {
            pq7 v1 = pq7.v1(i);
            if (z) {
                gq7Var = v1.K3;
            } else {
                gq7Var = v1.L3;
            }
            if (gq7Var != null) {
                fq7Var = gq7Var.d(i2);
            }
            b(fq7Var);
        }
        invalidate();
    }

    public final void b(fq7 fq7Var) {
        h8c h8cVar = this.d;
        if (fq7Var == null) {
            int i = l8c.m8;
            if (cn.B(l8c.u0(i, h8cVar)) > 0.8f) {
                this.f = l8c.u0(l8c.h6, h8cVar);
                return;
            } else if (cn.B(l8c.u0(i, h8cVar)) < 0.2f) {
                this.f = l8c.q1(0.5f, l8c.u0(l8c.u8, h8cVar));
                return;
            } else {
                this.f = l8c.s(l8c.u0(l8c.X5, h8cVar), l8c.q1(0.7f, dl8.H0(l8c.u0(i, h8cVar))));
                return;
            }
        }
        this.f = fq7Var.e(0, h8cVar);
    }

    public final void c(long j, boolean z, boolean z2) {
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        pn pnVar = this.c;
        if (i == 0) {
            pnVar.g(null, z2);
            if (this.b == null) {
                this.b = new z4c(xo6.M0(2131752236, null), 16.0f, null);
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
                this.b = new z4c(xo6.M0(2131752236, null), 16.0f, null);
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
        h8c h8cVar = this.d;
        super.dispatchDraw(canvas);
        f();
        pn pnVar = this.c;
        pnVar.k(Integer.valueOf(this.f));
        z4c z4cVar = this.b;
        if (z4cVar != null) {
            canvas2 = canvas;
            z4cVar.c((getMeasuredWidth() - this.b.j()) - cn.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, l8c.u0(l8c.k6, h8cVar), canvas2);
        } else {
            canvas2 = canvas;
            pnVar.draw(canvas2);
        }
        if (this.e) {
            if (h8cVar != null) {
                paint = h8cVar.c("paintDivider");
            } else {
                paint = l8c.h0;
            }
            Paint paint2 = paint;
            if (paint2 != null) {
                if (xo6.a0) {
                    M = 0.0f;
                } else {
                    M = cn.M(23.0f);
                }
                float f = M;
                float measuredHeight = getMeasuredHeight() - 1;
                int measuredWidth = getMeasuredWidth();
                if (xo6.a0) {
                    i = cn.M(23.0f);
                } else {
                    i = 0;
                }
                canvas2.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, paint2);
            }
        }
    }

    public final void e(int i) {
        p5b p5bVar = this.a;
        if (i <= 0) {
            p5bVar.i(null);
            return;
        }
        p5bVar.i(new ud(i, this.d, getContext(), false));
        p5bVar.setDrawablePadding(cn.M(6.0f));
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
        p5b p5bVar = this.a;
        if (p5bVar != null) {
            p5bVar.setTextColor(l8c.u0(l8c.A6, this.d));
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
