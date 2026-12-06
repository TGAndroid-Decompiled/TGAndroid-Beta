package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class ri1 extends FrameLayout implements kvb {
    public tta a;
    public hsb b;
    public hm c;
    public nvb d;
    public boolean e;
    public int f;

    public final void a(int i, int i2, boolean z) {
        hh7 hh7Var;
        gh7 gh7Var = null;
        if (i2 < 0) {
            b(null);
        } else if (i2 < 7) {
            this.f = svb.w0(svb.r8[i2], this.d);
        } else {
            qh7 s1 = qh7.s1(i);
            if (z) {
                hh7Var = s1.H3;
            } else {
                hh7Var = s1.I3;
            }
            if (hh7Var != null) {
                gh7Var = hh7Var.d(i2);
            }
            b(gh7Var);
        }
        invalidate();
    }

    public final void b(gh7 gh7Var) {
        nvb nvbVar = this.d;
        if (gh7Var == null) {
            int i = svb.s8;
            if (ul.B(svb.w0(i, nvbVar)) > 0.8f) {
                this.f = svb.w0(svb.n6, nvbVar);
                return;
            } else if (ul.B(svb.w0(i, nvbVar)) < 0.2f) {
                this.f = svb.r1(0.5f, svb.w0(svb.A8, nvbVar));
                return;
            } else {
                this.f = svb.v(svb.w0(svb.d6, nvbVar), svb.r1(0.7f, wa8.z0(svb.w0(i, nvbVar))));
                return;
            }
        }
        this.f = gh7Var.e(0, nvbVar);
    }

    public final void c(long j, boolean z, boolean z2) {
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        hm hmVar = this.c;
        if (i == 0) {
            hmVar.g(null, z2);
            if (this.b == null) {
                this.b = new hsb(fg6.M0(2131752270, null), 16.0f, null);
            }
        } else {
            hmVar.j(j, z2);
            this.b = null;
        }
        hmVar.m(z, z2);
    }

    public final void d(TLRPC.Document document) {
        hm hmVar = this.c;
        if (document == null) {
            hmVar.g(null, false);
            if (this.b == null) {
                this.b = new hsb(fg6.M0(2131752270, null), 16.0f, null);
            }
        } else {
            hmVar.i(document, false);
            this.b = null;
        }
        hmVar.m(false, false);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        Paint paint;
        float M;
        int i;
        nvb nvbVar = this.d;
        super.dispatchDraw(canvas);
        f();
        hm hmVar = this.c;
        hmVar.k(Integer.valueOf(this.f));
        hsb hsbVar = this.b;
        if (hsbVar != null) {
            canvas2 = canvas;
            hsbVar.c((getMeasuredWidth() - this.b.j()) - ul.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, svb.w0(svb.q6, nvbVar), canvas2);
        } else {
            canvas2 = canvas;
            hmVar.draw(canvas2);
        }
        if (this.e) {
            if (nvbVar != null) {
                paint = nvbVar.e("paintDivider");
            } else {
                paint = svb.j0;
            }
            Paint paint2 = paint;
            if (paint2 != null) {
                if (fg6.a0) {
                    M = 0.0f;
                } else {
                    M = ul.M(23.0f);
                }
                float f = M;
                float measuredHeight = getMeasuredHeight() - 1;
                int measuredWidth = getMeasuredWidth();
                if (fg6.a0) {
                    i = ul.M(23.0f);
                } else {
                    i = 0;
                }
                canvas2.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, paint2);
            }
        }
    }

    public final void e(int i) {
        tta ttaVar = this.a;
        if (i <= 0) {
            ttaVar.i(null);
            return;
        }
        ttaVar.i(new rc(i, this.d, getContext(), false));
        ttaVar.setDrawablePadding(ul.M(6.0f));
    }

    public final void f() {
        hm hmVar = this.c;
        hmVar.setBounds((getWidth() - hmVar.s) - ul.M(21.0f), (getHeight() - hmVar.s) / 2, getWidth() - ul.M(21.0f), (getHeight() + hmVar.s) / 2);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(50.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        tta ttaVar = this.a;
        if (ttaVar != null) {
            ttaVar.setTextColor(svb.w0(svb.G6, this.d));
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
