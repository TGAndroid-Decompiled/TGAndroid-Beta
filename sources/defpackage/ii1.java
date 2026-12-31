package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class ii1 extends FrameLayout implements tue {
    public kpa a;
    public ore b;
    public cn c;
    public wue d;
    public boolean e;
    public int f;

    public final void a(int i, int i2, boolean z) {
        a01 a01Var;
        wf7 wf7Var = null;
        if (i2 < 0) {
            b(null);
        } else if (i2 < 7) {
            this.f = ave.u0(ave.l8[i2], this.d);
        } else {
            gg7 w1 = gg7.w1(i);
            if (z) {
                a01Var = w1.K3;
            } else {
                a01Var = w1.L3;
            }
            if (a01Var != null) {
                wf7Var = a01Var.g(i2);
            }
            b(wf7Var);
        }
        invalidate();
    }

    public final void b(wf7 wf7Var) {
        wue wueVar = this.d;
        if (wf7Var == null) {
            int i = ave.m8;
            if (pm.B(ave.u0(i, wueVar)) > 0.8f) {
                this.f = ave.u0(ave.h6, wueVar);
                return;
            } else if (pm.B(ave.u0(i, wueVar)) < 0.2f) {
                this.f = ave.q1(0.5f, ave.u0(ave.u8, wueVar));
                return;
            } else {
                this.f = ave.s(ave.u0(ave.X5, wueVar), ave.q1(0.7f, w98.H0(ave.u0(i, wueVar))));
                return;
            }
        }
        this.f = wf7Var.e(0, wueVar);
    }

    public final void c(long j, boolean z, boolean z2) {
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        cn cnVar = this.c;
        if (i == 0) {
            cnVar.g(null, z2);
            if (this.b == null) {
                this.b = new ore(rf6.M0(2131752236, null), 16.0f, null);
            }
        } else {
            cnVar.j(j, z2);
            this.b = null;
        }
        cnVar.m(z, z2);
    }

    public final void d(TLRPC.Document document) {
        cn cnVar = this.c;
        if (document == null) {
            cnVar.g(null, false);
            if (this.b == null) {
                this.b = new ore(rf6.M0(2131752236, null), 16.0f, null);
            }
        } else {
            cnVar.i(document, false);
            this.b = null;
        }
        cnVar.m(false, false);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        Paint paint;
        float M;
        int i;
        wue wueVar = this.d;
        super.dispatchDraw(canvas);
        f();
        cn cnVar = this.c;
        cnVar.k(Integer.valueOf(this.f));
        ore oreVar = this.b;
        if (oreVar != null) {
            canvas2 = canvas;
            oreVar.c((getMeasuredWidth() - this.b.j()) - pm.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, ave.u0(ave.k6, wueVar), canvas2);
        } else {
            canvas2 = canvas;
            cnVar.draw(canvas2);
        }
        if (this.e) {
            if (wueVar != null) {
                paint = wueVar.c("paintDivider");
            } else {
                paint = ave.h0;
            }
            Paint paint2 = paint;
            if (paint2 != null) {
                if (rf6.a0) {
                    M = 0.0f;
                } else {
                    M = pm.M(23.0f);
                }
                float f = M;
                float measuredHeight = getMeasuredHeight() - 1;
                int measuredWidth = getMeasuredWidth();
                if (rf6.a0) {
                    i = pm.M(23.0f);
                } else {
                    i = 0;
                }
                canvas2.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, paint2);
            }
        }
    }

    public final void e(int i) {
        kpa kpaVar = this.a;
        if (i <= 0) {
            kpaVar.i(null);
            return;
        }
        kpaVar.i(new sd(i, this.d, getContext(), false));
        kpaVar.setDrawablePadding(pm.M(6.0f));
    }

    public final void f() {
        cn cnVar = this.c;
        cnVar.setBounds((getWidth() - cnVar.s) - pm.M(21.0f), (getHeight() - cnVar.s) / 2, getWidth() - pm.M(21.0f), (getHeight() + cnVar.s) / 2);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(50.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        kpa kpaVar = this.a;
        if (kpaVar != null) {
            kpaVar.setTextColor(ave.u0(ave.A6, this.d));
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
