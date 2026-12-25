package defpackage;

import android.graphics.Canvas;
import android.text.Layout;
public class o5c extends r5c {
    public final xpb p0;

    public o5c(xpb xpbVar, ab3 ab3Var) {
        this.p0 = xpbVar;
        this.g0 = ab3Var;
    }

    public final void V(Canvas canvas) {
        Layout staticTextLayout = this.p0.getStaticTextLayout();
        int u0 = d7c.u0(d7c.xe, this.g0);
        this.o.setColor(u0);
        this.p.setColor(u0);
        g(canvas, staticTextLayout, this.u, this.v, true, true, 0.0f);
    }

    @Override
    public final void h(int i, rn2 rn2Var, boolean z) {
        rn2Var.d = this.p0.getStaticTextLayout();
        rn2Var.b = 0.0f;
        rn2Var.c = 0.0f;
        rn2Var.a = 0;
    }

    @Override
    public final int j(int i, int i2, int i3, int i4, m5c m5cVar, boolean z) {
        n5c n5cVar = (n5c) m5cVar;
        if (i2 < 0) {
            i2 = 1;
        }
        Layout staticTextLayout = n5cVar.getStaticTextLayout();
        if (i2 > staticTextLayout.getLineBottom(staticTextLayout.getLineCount() - 1) + 0.0f) {
            i2 = (int) ((staticTextLayout.getLineBottom(staticTextLayout.getLineCount() - 1) + 0.0f) - 1.0f);
        }
        rn2 rn2Var = this.a0;
        Layout layout = (Layout) rn2Var.d;
        if (layout != null) {
            int i5 = (int) (i - rn2Var.c);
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
                    return rn2Var.a + layout.getOffsetForHorizontal(i6, i5);
                } catch (Exception e) {
                    rk4.g(e, true);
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
