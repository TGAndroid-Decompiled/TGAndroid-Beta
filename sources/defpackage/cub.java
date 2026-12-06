package defpackage;

import android.graphics.Canvas;
import android.text.Layout;
public class cub extends fub {
    public final yeb p0;

    public cub(yeb yebVar, b83 b83Var) {
        this.p0 = yebVar;
        this.g0 = b83Var;
    }

    public final void V(Canvas canvas) {
        Layout staticTextLayout = this.p0.getStaticTextLayout();
        int w0 = svb.w0(svb.De, this.g0);
        this.o.setColor(w0);
        this.p.setColor(w0);
        g(canvas, staticTextLayout, this.u, this.v, true, true, 0.0f);
    }

    @Override
    public final void h(int i, xk2 xk2Var, boolean z) {
        xk2Var.d = this.p0.getStaticTextLayout();
        xk2Var.b = 0.0f;
        xk2Var.c = 0.0f;
        xk2Var.a = 0;
    }

    @Override
    public final int j(int i, int i2, int i3, int i4, aub aubVar, boolean z) {
        bub bubVar = (bub) aubVar;
        if (i2 < 0) {
            i2 = 1;
        }
        Layout staticTextLayout = bubVar.getStaticTextLayout();
        if (i2 > staticTextLayout.getLineBottom(staticTextLayout.getLineCount() - 1) + 0.0f) {
            i2 = (int) ((staticTextLayout.getLineBottom(staticTextLayout.getLineCount() - 1) + 0.0f) - 1.0f);
        }
        xk2 xk2Var = this.a0;
        Layout layout = (Layout) xk2Var.d;
        if (layout != null) {
            int i5 = (int) (i - xk2Var.c);
            int i6 = 0;
            while (true) {
                if (i6 < layout.getLineCount()) {
                    if (i2 > layout.getLineTop(i6) + i4 && i2 < layout.getLineBottom(i6) + i4) {
                        break;
                    }
                    i6++;
                } else {
                    i6 = -1;
                    break;
                }
            }
            if (i6 >= 0) {
                try {
                    return xk2Var.a + layout.getOffsetForHorizontal(i6, i5);
                } catch (Exception e) {
                    if4.g(e, true);
                }
            }
        }
        return -1;
    }

    @Override
    public final int l() {
        Layout staticTextLayout = this.p0.getStaticTextLayout();
        return staticTextLayout.getLineBottom(0) - staticTextLayout.getLineTop(0);
    }
}
