package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class li1 extends FrameLayout implements ptb {
    public ura a;
    public nqb b;
    public bm c;
    public stb d;
    public boolean e;
    public int f;

    public final void a(int i, int i2, boolean z) {
        qg7 qg7Var;
        pg7 pg7Var = null;
        if (i2 < 0) {
            b(null);
        } else if (i2 < 7) {
            this.f = xtb.v0(xtb.r8[i2], this.d);
        } else {
            zg7 s1 = zg7.s1(i);
            if (z) {
                qg7Var = s1.F3;
            } else {
                qg7Var = s1.G3;
            }
            if (qg7Var != null) {
                pg7Var = qg7Var.d(i2);
            }
            b(pg7Var);
        }
        invalidate();
    }

    public final void b(pg7 pg7Var) {
        stb stbVar = this.d;
        if (pg7Var == null) {
            int i = xtb.s8;
            if (ol.B(xtb.v0(i, stbVar)) > 0.8f) {
                this.f = xtb.v0(xtb.n6, stbVar);
                return;
            } else if (ol.B(xtb.v0(i, stbVar)) < 0.2f) {
                this.f = xtb.p1(0.5f, xtb.v0(xtb.A8, stbVar));
                return;
            } else {
                this.f = xtb.v(xtb.v0(xtb.d6, stbVar), xtb.p1(0.7f, h98.z0(xtb.v0(i, stbVar))));
                return;
            }
        }
        this.f = pg7Var.e(0, stbVar);
    }

    public final void c(long j, boolean z, boolean z2) {
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        bm bmVar = this.c;
        if (i == 0) {
            bmVar.g(null, z2);
            if (this.b == null) {
                this.b = new nqb(pf6.M0(2131752269, null), 16.0f, null);
            }
        } else {
            bmVar.j(j, z2);
            this.b = null;
        }
        bmVar.m(z, z2);
    }

    public final void d(TLRPC.Document document) {
        bm bmVar = this.c;
        if (document == null) {
            bmVar.g(null, false);
            if (this.b == null) {
                this.b = new nqb(pf6.M0(2131752269, null), 16.0f, null);
            }
        } else {
            bmVar.i(document, false);
            this.b = null;
        }
        bmVar.m(false, false);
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
        bm bmVar = this.c;
        bmVar.k(Integer.valueOf(this.f));
        nqb nqbVar = this.b;
        if (nqbVar != null) {
            canvas2 = canvas;
            nqbVar.c((getMeasuredWidth() - this.b.j()) - ol.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, xtb.v0(xtb.q6, stbVar), canvas2);
        } else {
            canvas2 = canvas;
            bmVar.draw(canvas2);
        }
        if (this.e) {
            if (stbVar != null) {
                paint = stbVar.e("paintDivider");
            } else {
                paint = xtb.j0;
            }
            Paint paint2 = paint;
            if (paint2 != null) {
                if (pf6.a0) {
                    M = 0.0f;
                } else {
                    M = ol.M(23.0f);
                }
                float f = M;
                float measuredHeight = getMeasuredHeight() - 1;
                int measuredWidth = getMeasuredWidth();
                if (pf6.a0) {
                    i = ol.M(23.0f);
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
        uraVar.i(new oc(i, this.d, getContext(), false));
        uraVar.setDrawablePadding(ol.M(6.0f));
    }

    public final void f() {
        bm bmVar = this.c;
        bmVar.setBounds((getWidth() - bmVar.s) - ol.M(21.0f), (getHeight() - bmVar.s) / 2, getWidth() - ol.M(21.0f), (getHeight() + bmVar.s) / 2);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(50.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        ura uraVar = this.a;
        if (uraVar != null) {
            uraVar.setTextColor(xtb.v0(xtb.G6, this.d));
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
