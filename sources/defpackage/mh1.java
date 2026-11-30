package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class mh1 extends FrameLayout implements hqb {
    public qoa a;
    public enb b;
    public tl c;
    public kqb d;
    public boolean e;
    public int f;

    public final void a(int i, int i2, boolean z) {
        td7 td7Var;
        sd7 sd7Var = null;
        if (i2 < 0) {
            b(null);
        } else if (i2 < 7) {
            this.f = pqb.v0(pqb.r8[i2], this.d);
        } else {
            ce7 s1 = ce7.s1(i);
            if (z) {
                td7Var = s1.F3;
            } else {
                td7Var = s1.G3;
            }
            if (td7Var != null) {
                sd7Var = td7Var.d(i2);
            }
            b(sd7Var);
        }
        invalidate();
    }

    public final void b(sd7 sd7Var) {
        kqb kqbVar = this.d;
        if (sd7Var == null) {
            int i = pqb.s8;
            if (gl.B(pqb.v0(i, kqbVar)) > 0.8f) {
                this.f = pqb.v0(pqb.n6, kqbVar);
                return;
            } else if (gl.B(pqb.v0(i, kqbVar)) < 0.2f) {
                this.f = pqb.p1(0.5f, pqb.v0(pqb.A8, kqbVar));
                return;
            } else {
                this.f = pqb.v(pqb.v0(pqb.d6, kqbVar), pqb.p1(0.7f, g68.y0(pqb.v0(i, kqbVar))));
                return;
            }
        }
        this.f = sd7Var.e(0, kqbVar);
    }

    public final void c(long j, boolean z, boolean z2) {
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        tl tlVar = this.c;
        if (i == 0) {
            tlVar.g(null, z2);
            if (this.b == null) {
                this.b = new enb(sc6.M0(2131752269, null), 16.0f, null);
            }
        } else {
            tlVar.j(j, z2);
            this.b = null;
        }
        tlVar.m(z, z2);
    }

    public final void d(TLRPC.Document document) {
        tl tlVar = this.c;
        if (document == null) {
            tlVar.g(null, false);
            if (this.b == null) {
                this.b = new enb(sc6.M0(2131752269, null), 16.0f, null);
            }
        } else {
            tlVar.i(document, false);
            this.b = null;
        }
        tlVar.m(false, false);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        Paint paint;
        float M;
        int i;
        kqb kqbVar = this.d;
        super.dispatchDraw(canvas);
        f();
        tl tlVar = this.c;
        tlVar.k(Integer.valueOf(this.f));
        enb enbVar = this.b;
        if (enbVar != null) {
            canvas2 = canvas;
            enbVar.c((getMeasuredWidth() - this.b.j()) - gl.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, pqb.v0(pqb.q6, kqbVar), canvas2);
        } else {
            canvas2 = canvas;
            tlVar.draw(canvas2);
        }
        if (this.e) {
            if (kqbVar != null) {
                paint = kqbVar.d("paintDivider");
            } else {
                paint = pqb.j0;
            }
            Paint paint2 = paint;
            if (paint2 != null) {
                if (sc6.a0) {
                    M = 0.0f;
                } else {
                    M = gl.M(23.0f);
                }
                float f = M;
                float measuredHeight = getMeasuredHeight() - 1;
                int measuredWidth = getMeasuredWidth();
                if (sc6.a0) {
                    i = gl.M(23.0f);
                } else {
                    i = 0;
                }
                canvas2.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, paint2);
            }
        }
    }

    public final void e(int i) {
        qoa qoaVar = this.a;
        if (i <= 0) {
            qoaVar.i(null);
            return;
        }
        qoaVar.i(new gc(i, this.d, getContext(), false));
        qoaVar.setDrawablePadding(gl.M(6.0f));
    }

    public final void f() {
        tl tlVar = this.c;
        tlVar.setBounds((getWidth() - tlVar.s) - gl.M(21.0f), (getHeight() - tlVar.s) / 2, getWidth() - gl.M(21.0f), (getHeight() + tlVar.s) / 2);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(50.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        qoa qoaVar = this.a;
        if (qoaVar != null) {
            qoaVar.setTextColor(pqb.v0(pqb.G6, this.d));
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
