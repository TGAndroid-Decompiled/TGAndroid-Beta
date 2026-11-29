package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class ki1 extends FrameLayout implements tqb {
    public yoa a;
    public qnb b;
    public um c;
    public wqb d;
    public boolean e;
    public int f;

    public final void a(int i, int i2, boolean z) {
        pe7 pe7Var;
        oe7 oe7Var = null;
        if (i2 < 0) {
            b(null);
        } else if (i2 < 7) {
            this.f = brb.v0(brb.r8[i2], this.d);
        } else {
            ye7 t1 = ye7.t1(i);
            if (z) {
                pe7Var = t1.F3;
            } else {
                pe7Var = t1.G3;
            }
            if (pe7Var != null) {
                oe7Var = pe7Var.d(i2);
            }
            b(oe7Var);
        }
        invalidate();
    }

    public final void b(oe7 oe7Var) {
        wqb wqbVar = this.d;
        if (oe7Var == null) {
            int i = brb.s8;
            if (hm.B(brb.v0(i, wqbVar)) > 0.8f) {
                this.f = brb.v0(brb.n6, wqbVar);
                return;
            } else if (hm.B(brb.v0(i, wqbVar)) < 0.2f) {
                this.f = brb.p1(0.5f, brb.v0(brb.A8, wqbVar));
                return;
            } else {
                this.f = brb.v(brb.v0(brb.d6, wqbVar), brb.p1(0.7f, p68.z0(brb.v0(i, wqbVar))));
                return;
            }
        }
        this.f = oe7Var.e(0, wqbVar);
    }

    public final void c(long j, boolean z, boolean z2) {
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        um umVar = this.c;
        if (i == 0) {
            umVar.g(null, z2);
            if (this.b == null) {
                this.b = new qnb(nd6.M0(2131752245, null), 16.0f, null);
            }
        } else {
            umVar.j(j, z2);
            this.b = null;
        }
        umVar.m(z, z2);
    }

    public final void d(TLRPC.Document document) {
        um umVar = this.c;
        if (document == null) {
            umVar.g(null, false);
            if (this.b == null) {
                this.b = new qnb(nd6.M0(2131752245, null), 16.0f, null);
            }
        } else {
            umVar.i(document, false);
            this.b = null;
        }
        umVar.m(false, false);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        Paint paint;
        float L;
        int i;
        wqb wqbVar = this.d;
        super.dispatchDraw(canvas);
        f();
        um umVar = this.c;
        umVar.k(Integer.valueOf(this.f));
        qnb qnbVar = this.b;
        if (qnbVar != null) {
            canvas2 = canvas;
            qnbVar.c((getMeasuredWidth() - this.b.j()) - hm.L(19.0f), getMeasuredHeight() / 2.0f, 1.0f, brb.v0(brb.q6, wqbVar), canvas2);
        } else {
            canvas2 = canvas;
            umVar.draw(canvas2);
        }
        if (this.e) {
            if (wqbVar != null) {
                paint = wqbVar.d("paintDivider");
            } else {
                paint = brb.j0;
            }
            Paint paint2 = paint;
            if (paint2 != null) {
                if (nd6.a0) {
                    L = 0.0f;
                } else {
                    L = hm.L(23.0f);
                }
                float f = L;
                float measuredHeight = getMeasuredHeight() - 1;
                int measuredWidth = getMeasuredWidth();
                if (nd6.a0) {
                    i = hm.L(23.0f);
                } else {
                    i = 0;
                }
                canvas2.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, paint2);
            }
        }
    }

    public final void e(int i) {
        yoa yoaVar = this.a;
        if (i <= 0) {
            yoaVar.i(null);
            return;
        }
        yoaVar.i(new id(i, this.d, getContext(), false));
        yoaVar.setDrawablePadding(hm.L(6.0f));
    }

    public final void f() {
        um umVar = this.c;
        umVar.setBounds((getWidth() - umVar.s) - hm.L(21.0f), (getHeight() - umVar.s) / 2, getWidth() - hm.L(21.0f), (getHeight() + umVar.s) / 2);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(50.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        yoa yoaVar = this.a;
        if (yoaVar != null) {
            yoaVar.setTextColor(brb.v0(brb.G6, this.d));
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
