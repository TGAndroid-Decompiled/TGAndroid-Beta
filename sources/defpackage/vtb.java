package defpackage;

import android.graphics.Canvas;
import android.text.Layout;
public class vtb extends ytb {
    public final peb p0;

    public vtb(peb pebVar, w73 w73Var) {
        this.p0 = pebVar;
        this.g0 = w73Var;
    }

    public final void V(Canvas canvas) {
        Layout staticTextLayout = this.p0.getStaticTextLayout();
        int v0 = lvb.v0(lvb.De, this.g0);
        this.o.setColor(v0);
        this.p.setColor(v0);
        g(canvas, staticTextLayout, this.u, this.v, true, true, 0.0f);
    }

    @Override
    public final void h(int i, sk2 sk2Var, boolean z) {
        sk2Var.d = this.p0.getStaticTextLayout();
        sk2Var.b = 0.0f;
        sk2Var.c = 0.0f;
        sk2Var.a = 0;
    }

    @Override
    public final int j(int i, int i2, int i3, int i4, ttb ttbVar, boolean z) {
        utb utbVar = (utb) ttbVar;
        if (i2 < 0) {
            i2 = 1;
        }
        Layout staticTextLayout = utbVar.getStaticTextLayout();
        if (i2 > staticTextLayout.getLineBottom(staticTextLayout.getLineCount() - 1) + 0.0f) {
            i2 = (int) ((staticTextLayout.getLineBottom(staticTextLayout.getLineCount() - 1) + 0.0f) - 1.0f);
        }
        sk2 sk2Var = this.a0;
        Layout layout = (Layout) sk2Var.d;
        if (layout != null) {
            int i5 = (int) (i - sk2Var.c);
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
                    return sk2Var.a + layout.getOffsetForHorizontal(i6, i5);
                } catch (Exception e) {
                    ef4.g(e, true);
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
