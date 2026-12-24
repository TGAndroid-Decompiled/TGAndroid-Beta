package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class ti1 extends FrameLayout implements h0c {
    public xxa a;
    public dxb b;
    public om c;
    public k0c d;
    public boolean e;
    public int f;

    public final void a(int i, int i2, boolean z) {
        gk7 gk7Var;
        fk7 fk7Var = null;
        if (i2 < 0) {
            b(null);
        } else if (i2 < 7) {
            this.f = p0c.u0(p0c.l8[i2], this.d);
        } else {
            pk7 u1 = pk7.u1(i);
            if (z) {
                gk7Var = u1.H3;
            } else {
                gk7Var = u1.I3;
            }
            if (gk7Var != null) {
                fk7Var = gk7Var.d(i2);
            }
            b(fk7Var);
        }
        invalidate();
    }

    public final void b(fk7 fk7Var) {
        k0c k0cVar = this.d;
        if (fk7Var == null) {
            int i = p0c.m8;
            if (bm.B(p0c.u0(i, k0cVar)) > 0.8f) {
                this.f = p0c.u0(p0c.h6, k0cVar);
                return;
            } else if (bm.B(p0c.u0(i, k0cVar)) < 0.2f) {
                this.f = p0c.p1(0.5f, p0c.u0(p0c.u8, k0cVar));
                return;
            } else {
                this.f = p0c.s(p0c.u0(p0c.X5, k0cVar), p0c.p1(0.7f, oe8.A0(p0c.u0(i, k0cVar))));
                return;
            }
        }
        this.f = fk7Var.e(0, k0cVar);
    }

    public final void c(long j, boolean z, boolean z2) {
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        om omVar = this.c;
        if (i == 0) {
            omVar.g(null, z2);
            if (this.b == null) {
                this.b = new dxb(wi6.M0(2131752268, null), 16.0f, null);
            }
        } else {
            omVar.j(j, z2);
            this.b = null;
        }
        omVar.m(z, z2);
    }

    public final void d(TLRPC.Document document) {
        om omVar = this.c;
        if (document == null) {
            omVar.g(null, false);
            if (this.b == null) {
                this.b = new dxb(wi6.M0(2131752268, null), 16.0f, null);
            }
        } else {
            omVar.i(document, false);
            this.b = null;
        }
        omVar.m(false, false);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        Paint paint;
        float M;
        int i;
        k0c k0cVar = this.d;
        super.dispatchDraw(canvas);
        f();
        om omVar = this.c;
        omVar.k(Integer.valueOf(this.f));
        dxb dxbVar = this.b;
        if (dxbVar != null) {
            canvas2 = canvas;
            dxbVar.c((getMeasuredWidth() - this.b.j()) - bm.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, p0c.u0(p0c.k6, k0cVar), canvas2);
        } else {
            canvas2 = canvas;
            omVar.draw(canvas2);
        }
        if (this.e) {
            if (k0cVar != null) {
                paint = k0cVar.c("paintDivider");
            } else {
                paint = p0c.h0;
            }
            Paint paint2 = paint;
            if (paint2 != null) {
                if (wi6.a0) {
                    M = 0.0f;
                } else {
                    M = bm.M(23.0f);
                }
                float f = M;
                float measuredHeight = getMeasuredHeight() - 1;
                int measuredWidth = getMeasuredWidth();
                if (wi6.a0) {
                    i = bm.M(23.0f);
                } else {
                    i = 0;
                }
                canvas2.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, paint2);
            }
        }
    }

    public final void e(int i) {
        xxa xxaVar = this.a;
        if (i <= 0) {
            xxaVar.i(null);
            return;
        }
        xxaVar.i(new sc(i, this.d, getContext(), false));
        xxaVar.setDrawablePadding(bm.M(6.0f));
    }

    public final void f() {
        om omVar = this.c;
        omVar.setBounds((getWidth() - omVar.s) - bm.M(21.0f), (getHeight() - omVar.s) / 2, getWidth() - bm.M(21.0f), (getHeight() + omVar.s) / 2);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(50.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        xxa xxaVar = this.a;
        if (xxaVar != null) {
            xxaVar.setTextColor(p0c.u0(p0c.A6, this.d));
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
