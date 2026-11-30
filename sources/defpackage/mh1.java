package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class mh1 extends FrameLayout implements qrb {
    public xpa a;
    public mob b;
    public ul c;
    public trb d;
    public boolean e;
    public int f;

    public final void a(int i, int i2, boolean z) {
        ve7 ve7Var;
        ue7 ue7Var = null;
        if (i2 < 0) {
            b(null);
        } else if (i2 < 7) {
            this.f = xrb.v0(xrb.r8[i2], this.d);
        } else {
            ef7 s1 = ef7.s1(i);
            if (z) {
                ve7Var = s1.F3;
            } else {
                ve7Var = s1.G3;
            }
            if (ve7Var != null) {
                ue7Var = ve7Var.d(i2);
            }
            b(ue7Var);
        }
        invalidate();
    }

    public final void b(ue7 ue7Var) {
        trb trbVar = this.d;
        if (ue7Var == null) {
            int i = xrb.s8;
            if (hl.B(xrb.v0(i, trbVar)) > 0.8f) {
                this.f = xrb.v0(xrb.n6, trbVar);
                return;
            } else if (hl.B(xrb.v0(i, trbVar)) < 0.2f) {
                this.f = xrb.p1(0.5f, xrb.v0(xrb.A8, trbVar));
                return;
            } else {
                this.f = xrb.v(xrb.v0(xrb.d6, trbVar), xrb.p1(0.7f, n78.y0(xrb.v0(i, trbVar))));
                return;
            }
        }
        this.f = ue7Var.e(0, trbVar);
    }

    public final void c(long j, boolean z, boolean z2) {
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        ul ulVar = this.c;
        if (i == 0) {
            ulVar.g(null, z2);
            if (this.b == null) {
                this.b = new mob(xd6.M0(2131752269, null), 16.0f, null);
            }
        } else {
            ulVar.j(j, z2);
            this.b = null;
        }
        ulVar.m(z, z2);
    }

    public final void d(TLRPC.Document document) {
        ul ulVar = this.c;
        if (document == null) {
            ulVar.g(null, false);
            if (this.b == null) {
                this.b = new mob(xd6.M0(2131752269, null), 16.0f, null);
            }
        } else {
            ulVar.i(document, false);
            this.b = null;
        }
        ulVar.m(false, false);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        Paint paint;
        float M;
        int i;
        trb trbVar = this.d;
        super.dispatchDraw(canvas);
        f();
        ul ulVar = this.c;
        ulVar.k(Integer.valueOf(this.f));
        mob mobVar = this.b;
        if (mobVar != null) {
            canvas2 = canvas;
            mobVar.c((getMeasuredWidth() - this.b.j()) - hl.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, xrb.v0(xrb.q6, trbVar), canvas2);
        } else {
            canvas2 = canvas;
            ulVar.draw(canvas2);
        }
        if (this.e) {
            if (trbVar != null) {
                paint = trbVar.d("paintDivider");
            } else {
                paint = xrb.j0;
            }
            Paint paint2 = paint;
            if (paint2 != null) {
                if (xd6.a0) {
                    M = 0.0f;
                } else {
                    M = hl.M(23.0f);
                }
                float f = M;
                float measuredHeight = getMeasuredHeight() - 1;
                int measuredWidth = getMeasuredWidth();
                if (xd6.a0) {
                    i = hl.M(23.0f);
                } else {
                    i = 0;
                }
                canvas2.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, paint2);
            }
        }
    }

    public final void e(int i) {
        xpa xpaVar = this.a;
        if (i <= 0) {
            xpaVar.i(null);
            return;
        }
        xpaVar.i(new hc(i, this.d, getContext(), false));
        xpaVar.setDrawablePadding(hl.M(6.0f));
    }

    public final void f() {
        ul ulVar = this.c;
        ulVar.setBounds((getWidth() - ulVar.s) - hl.M(21.0f), (getHeight() - ulVar.s) / 2, getWidth() - hl.M(21.0f), (getHeight() + ulVar.s) / 2);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hl.M(50.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        xpa xpaVar = this.a;
        if (xpaVar != null) {
            xpaVar.setTextColor(xrb.v0(xrb.G6, this.d));
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
