package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class vi1 extends FrameLayout implements fwb {
    public qua a;
    public dtb b;
    public om c;
    public iwb d;
    public boolean e;
    public int f;

    public final void a(int i, int i2, boolean z) {
        oi7 oi7Var;
        ni7 ni7Var = null;
        if (i2 < 0) {
            b(null);
        } else if (i2 < 7) {
            this.f = nwb.w0(nwb.r8[i2], this.d);
        } else {
            xi7 s1 = xi7.s1(i);
            if (z) {
                oi7Var = s1.H3;
            } else {
                oi7Var = s1.I3;
            }
            if (oi7Var != null) {
                ni7Var = oi7Var.d(i2);
            }
            b(ni7Var);
        }
        invalidate();
    }

    public final void b(ni7 ni7Var) {
        iwb iwbVar = this.d;
        if (ni7Var == null) {
            int i = nwb.s8;
            if (bm.B(nwb.w0(i, iwbVar)) > 0.8f) {
                this.f = nwb.w0(nwb.n6, iwbVar);
                return;
            } else if (bm.B(nwb.w0(i, iwbVar)) < 0.2f) {
                this.f = nwb.r1(0.5f, nwb.w0(nwb.A8, iwbVar));
                return;
            } else {
                this.f = nwb.v(nwb.w0(nwb.d6, iwbVar), nwb.r1(0.7f, bc8.z0(nwb.w0(i, iwbVar))));
                return;
            }
        }
        this.f = ni7Var.e(0, iwbVar);
    }

    public final void c(long j, boolean z, boolean z2) {
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        om omVar = this.c;
        if (i == 0) {
            omVar.g(null, z2);
            if (this.b == null) {
                this.b = new dtb(kh6.M0(2131752270, null), 16.0f, null);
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
                this.b = new dtb(kh6.M0(2131752270, null), 16.0f, null);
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
        iwb iwbVar = this.d;
        super.dispatchDraw(canvas);
        f();
        om omVar = this.c;
        omVar.k(Integer.valueOf(this.f));
        dtb dtbVar = this.b;
        if (dtbVar != null) {
            canvas2 = canvas;
            dtbVar.c((getMeasuredWidth() - this.b.j()) - bm.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, nwb.w0(nwb.q6, iwbVar), canvas2);
        } else {
            canvas2 = canvas;
            omVar.draw(canvas2);
        }
        if (this.e) {
            if (iwbVar != null) {
                paint = iwbVar.e("paintDivider");
            } else {
                paint = nwb.j0;
            }
            Paint paint2 = paint;
            if (paint2 != null) {
                if (kh6.a0) {
                    M = 0.0f;
                } else {
                    M = bm.M(23.0f);
                }
                float f = M;
                float measuredHeight = getMeasuredHeight() - 1;
                int measuredWidth = getMeasuredWidth();
                if (kh6.a0) {
                    i = bm.M(23.0f);
                } else {
                    i = 0;
                }
                canvas2.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, paint2);
            }
        }
    }

    public final void e(int i) {
        qua quaVar = this.a;
        if (i <= 0) {
            quaVar.i(null);
            return;
        }
        quaVar.i(new sc(i, this.d, getContext(), false));
        quaVar.setDrawablePadding(bm.M(6.0f));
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
        qua quaVar = this.a;
        if (quaVar != null) {
            quaVar.setTextColor(nwb.w0(nwb.G6, this.d));
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
