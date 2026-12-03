package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class mi1 extends FrameLayout implements ptb {
    public ura a;
    public nqb b;
    public cm c;
    public stb d;
    public boolean e;
    public int f;

    public final void a(int i, int i2, boolean z) {
        rg7 rg7Var;
        qg7 qg7Var = null;
        if (i2 < 0) {
            b(null);
        } else if (i2 < 7) {
            this.f = wtb.v0(wtb.r8[i2], this.d);
        } else {
            ah7 s1 = ah7.s1(i);
            if (z) {
                rg7Var = s1.H3;
            } else {
                rg7Var = s1.I3;
            }
            if (rg7Var != null) {
                qg7Var = rg7Var.d(i2);
            }
            b(qg7Var);
        }
        invalidate();
    }

    public final void b(qg7 qg7Var) {
        stb stbVar = this.d;
        if (qg7Var == null) {
            int i = wtb.s8;
            if (pl.B(wtb.v0(i, stbVar)) > 0.8f) {
                this.f = wtb.v0(wtb.n6, stbVar);
                return;
            } else if (pl.B(wtb.v0(i, stbVar)) < 0.2f) {
                this.f = wtb.p1(0.5f, wtb.v0(wtb.A8, stbVar));
                return;
            } else {
                this.f = wtb.v(wtb.v0(wtb.d6, stbVar), wtb.p1(0.7f, h98.z0(wtb.v0(i, stbVar))));
                return;
            }
        }
        this.f = qg7Var.e(0, stbVar);
    }

    public final void c(long j, boolean z, boolean z2) {
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        cm cmVar = this.c;
        if (i == 0) {
            cmVar.g(null, z2);
            if (this.b == null) {
                this.b = new nqb(qf6.M0(2131752269, null), 16.0f, null);
            }
        } else {
            cmVar.j(j, z2);
            this.b = null;
        }
        cmVar.m(z, z2);
    }

    public final void d(TLRPC.Document document) {
        cm cmVar = this.c;
        if (document == null) {
            cmVar.g(null, false);
            if (this.b == null) {
                this.b = new nqb(qf6.M0(2131752269, null), 16.0f, null);
            }
        } else {
            cmVar.i(document, false);
            this.b = null;
        }
        cmVar.m(false, false);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        Paint paint;
        float M;
        int i;
        stb stbVar = this.d;
        super.dispatchDraw(canvas);
        f();
        cm cmVar = this.c;
        cmVar.k(Integer.valueOf(this.f));
        nqb nqbVar = this.b;
        if (nqbVar != null) {
            canvas2 = canvas;
            nqbVar.c((getMeasuredWidth() - this.b.j()) - pl.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, wtb.v0(wtb.q6, stbVar), canvas2);
        } else {
            canvas2 = canvas;
            cmVar.draw(canvas2);
        }
        if (this.e) {
            if (stbVar != null) {
                paint = stbVar.e("paintDivider");
            } else {
                paint = wtb.j0;
            }
            Paint paint2 = paint;
            if (paint2 != null) {
                if (qf6.a0) {
                    M = 0.0f;
                } else {
                    M = pl.M(23.0f);
                }
                float f = M;
                float measuredHeight = getMeasuredHeight() - 1;
                int measuredWidth = getMeasuredWidth();
                if (qf6.a0) {
                    i = pl.M(23.0f);
                } else {
                    i = 0;
                }
                canvas2.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, paint2);
            }
        }
    }

    public final void e(int i) {
        ura uraVar = this.a;
        if (i <= 0) {
            uraVar.i(null);
            return;
        }
        uraVar.i(new pc(i, this.d, getContext(), false));
        uraVar.setDrawablePadding(pl.M(6.0f));
    }

    public final void f() {
        cm cmVar = this.c;
        cmVar.setBounds((getWidth() - cmVar.s) - pl.M(21.0f), (getHeight() - cmVar.s) / 2, getWidth() - pl.M(21.0f), (getHeight() + cmVar.s) / 2);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(50.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        ura uraVar = this.a;
        if (uraVar != null) {
            uraVar.setTextColor(wtb.v0(wtb.G6, this.d));
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
