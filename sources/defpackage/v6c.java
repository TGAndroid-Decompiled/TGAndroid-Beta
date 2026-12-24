package defpackage;

import android.graphics.Canvas;
import android.text.Layout;
public class v6c extends y6c {
    public final wqb p0;

    public v6c(wqb wqbVar, cb3 cb3Var) {
        this.p0 = wqbVar;
        this.g0 = cb3Var;
    }

    public final void V(Canvas canvas) {
        Layout staticTextLayout = this.p0.getStaticTextLayout();
        int u0 = l8c.u0(l8c.xe, this.g0);
        this.o.setColor(u0);
        this.p.setColor(u0);
        g(canvas, staticTextLayout, this.u, this.v, true, true, 0.0f);
    }

    @Override
    public final void h(int i, tn2 tn2Var, boolean z) {
        tn2Var.d = this.p0.getStaticTextLayout();
        tn2Var.b = 0.0f;
        tn2Var.c = 0.0f;
        tn2Var.a = 0;
    }

    @Override
    public final int j(int i, int i2, int i3, int i4, t6c t6cVar, boolean z) {
        u6c u6cVar = (u6c) t6cVar;
        if (i2 < 0) {
            i2 = 1;
        }
        Layout staticTextLayout = u6cVar.getStaticTextLayout();
        if (i2 > staticTextLayout.getLineBottom(staticTextLayout.getLineCount() - 1) + 0.0f) {
            i2 = (int) ((staticTextLayout.getLineBottom(staticTextLayout.getLineCount() - 1) + 0.0f) - 1.0f);
        }
        tn2 tn2Var = this.a0;
        Layout layout = (Layout) tn2Var.d;
        if (layout != null) {
            int i5 = (int) (i - tn2Var.c);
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
                    return tn2Var.a + layout.getOffsetForHorizontal(i6, i5);
                } catch (Exception e) {
                    tk4.g(e, true);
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
