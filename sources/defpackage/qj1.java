package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class qj1 extends FrameLayout implements c6c {
    public t3b a;
    public y2c b;
    public pm c;
    public f6c d;
    public boolean e;
    public int f;

    public final void a(int i, int i2, boolean z) {
        vo7 vo7Var;
        uo7 uo7Var = null;
        if (i2 < 0) {
            b(null);
        } else if (i2 < 7) {
            this.f = j6c.u0(j6c.l8[i2], this.d);
        } else {
            ep7 s1 = ep7.s1(i);
            if (z) {
                vo7Var = s1.K3;
            } else {
                vo7Var = s1.L3;
            }
            if (vo7Var != null) {
                uo7Var = vo7Var.d(i2);
            }
            b(uo7Var);
        }
        invalidate();
    }

    public final void b(uo7 uo7Var) {
        f6c f6cVar = this.d;
        if (uo7Var == null) {
            int i = j6c.m8;
            if (cm.B(j6c.u0(i, f6cVar)) > 0.8f) {
                this.f = j6c.u0(j6c.h6, f6cVar);
                return;
            } else if (cm.B(j6c.u0(i, f6cVar)) < 0.2f) {
                this.f = j6c.p1(0.5f, j6c.u0(j6c.u8, f6cVar));
                return;
            } else {
                this.f = j6c.s(j6c.u0(j6c.X5, f6cVar), j6c.p1(0.7f, qj8.H0(j6c.u0(i, f6cVar))));
                return;
            }
        }
        this.f = uo7Var.e(0, f6cVar);
    }

    public final void c(long j, boolean z, boolean z2) {
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        pm pmVar = this.c;
        if (i == 0) {
            pmVar.g(null, z2);
            if (this.b == null) {
                this.b = new y2c(on6.M0(2131752271, null), 16.0f, null);
            }
        } else {
            pmVar.j(j, z2);
            this.b = null;
        }
        pmVar.m(z, z2);
    }

    public final void d(TLRPC.Document document) {
        pm pmVar = this.c;
        if (document == null) {
            pmVar.g(null, false);
            if (this.b == null) {
                this.b = new y2c(on6.M0(2131752271, null), 16.0f, null);
            }
        } else {
            pmVar.i(document, false);
            this.b = null;
        }
        pmVar.m(false, false);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        Paint paint;
        float M;
        int i;
        f6c f6cVar = this.d;
        super.dispatchDraw(canvas);
        f();
        pm pmVar = this.c;
        pmVar.k(Integer.valueOf(this.f));
        y2c y2cVar = this.b;
        if (y2cVar != null) {
            canvas2 = canvas;
            y2cVar.c((getMeasuredWidth() - this.b.j()) - cm.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, j6c.u0(j6c.k6, f6cVar), canvas2);
        } else {
            canvas2 = canvas;
            pmVar.draw(canvas2);
        }
        if (this.e) {
            if (f6cVar != null) {
                paint = f6cVar.c("paintDivider");
            } else {
                paint = j6c.h0;
            }
            Paint paint2 = paint;
            if (paint2 != null) {
                if (on6.a0) {
                    M = 0.0f;
                } else {
                    M = cm.M(23.0f);
                }
                float f = M;
                float measuredHeight = getMeasuredHeight() - 1;
                int measuredWidth = getMeasuredWidth();
                if (on6.a0) {
                    i = cm.M(23.0f);
                } else {
                    i = 0;
                }
                canvas2.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, paint2);
            }
        }
    }

    public final void e(int i) {
        t3b t3bVar = this.a;
        if (i <= 0) {
            t3bVar.i(null);
            return;
        }
        t3bVar.i(new sc(i, this.d, getContext(), false));
        t3bVar.setDrawablePadding(cm.M(6.0f));
    }

    public final void f() {
        pm pmVar = this.c;
        pmVar.setBounds((getWidth() - pmVar.s) - cm.M(21.0f), (getHeight() - pmVar.s) / 2, getWidth() - cm.M(21.0f), (getHeight() + pmVar.s) / 2);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(50.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        t3b t3bVar = this.a;
        if (t3bVar != null) {
            t3bVar.setTextColor(j6c.u0(j6c.A6, this.d));
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
