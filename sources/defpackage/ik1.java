package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class ik1 extends FrameLayout implements hrd {
    public i5b a;
    public eod b;
    public nn c;
    public krd d;
    public boolean e;
    public int f;

    public final void a(int i, int i2, boolean z) {
        bq7 bq7Var;
        aq7 aq7Var = null;
        if (i2 < 0) {
            b(null);
        } else if (i2 < 7) {
            this.f = ord.u0(ord.l8[i2], this.d);
        } else {
            kq7 w1 = kq7.w1(i);
            if (z) {
                bq7Var = w1.K3;
            } else {
                bq7Var = w1.L3;
            }
            if (bq7Var != null) {
                aq7Var = bq7Var.d(i2);
            }
            b(aq7Var);
        }
        invalidate();
    }

    public final void b(aq7 aq7Var) {
        krd krdVar = this.d;
        if (aq7Var == null) {
            int i = ord.m8;
            if (an.B(ord.u0(i, krdVar)) > 0.8f) {
                this.f = ord.u0(ord.h6, krdVar);
                return;
            } else if (an.B(ord.u0(i, krdVar)) < 0.2f) {
                this.f = ord.q1(0.5f, ord.u0(ord.u8, krdVar));
                return;
            } else {
                this.f = ord.s(ord.u0(ord.X5, krdVar), ord.q1(0.7f, yk8.H0(ord.u0(i, krdVar))));
                return;
            }
        }
        this.f = aq7Var.e(0, krdVar);
    }

    public final void c(long j, boolean z, boolean z2) {
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        nn nnVar = this.c;
        if (i == 0) {
            nnVar.g(null, z2);
            if (this.b == null) {
                this.b = new eod(qo6.M0(2131752236, null), 16.0f, null);
            }
        } else {
            nnVar.j(j, z2);
            this.b = null;
        }
        nnVar.m(z, z2);
    }

    public final void d(TLRPC.Document document) {
        nn nnVar = this.c;
        if (document == null) {
            nnVar.g(null, false);
            if (this.b == null) {
                this.b = new eod(qo6.M0(2131752236, null), 16.0f, null);
            }
        } else {
            nnVar.i(document, false);
            this.b = null;
        }
        nnVar.m(false, false);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        Paint paint;
        float M;
        int i;
        krd krdVar = this.d;
        super.dispatchDraw(canvas);
        f();
        nn nnVar = this.c;
        nnVar.k(Integer.valueOf(this.f));
        eod eodVar = this.b;
        if (eodVar != null) {
            canvas2 = canvas;
            eodVar.c((getMeasuredWidth() - this.b.j()) - an.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, ord.u0(ord.k6, krdVar), canvas2);
        } else {
            canvas2 = canvas;
            nnVar.draw(canvas2);
        }
        if (this.e) {
            if (krdVar != null) {
                paint = krdVar.c("paintDivider");
            } else {
                paint = ord.h0;
            }
            Paint paint2 = paint;
            if (paint2 != null) {
                if (qo6.a0) {
                    M = 0.0f;
                } else {
                    M = an.M(23.0f);
                }
                float f = M;
                float measuredHeight = getMeasuredHeight() - 1;
                int measuredWidth = getMeasuredWidth();
                if (qo6.a0) {
                    i = an.M(23.0f);
                } else {
                    i = 0;
                }
                canvas2.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, paint2);
            }
        }
    }

    public final void e(int i) {
        i5b i5bVar = this.a;
        if (i <= 0) {
            i5bVar.i(null);
            return;
        }
        i5bVar.i(new ud(i, this.d, getContext(), false));
        i5bVar.setDrawablePadding(an.M(6.0f));
    }

    public final void f() {
        nn nnVar = this.c;
        nnVar.setBounds((getWidth() - nnVar.s) - an.M(21.0f), (getHeight() - nnVar.s) / 2, getWidth() - an.M(21.0f), (getHeight() + nnVar.s) / 2);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(50.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        i5b i5bVar = this.a;
        if (i5bVar != null) {
            i5bVar.setTextColor(ord.u0(ord.A6, this.d));
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
