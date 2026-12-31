package defpackage;

import android.graphics.Canvas;
import android.text.Layout;
public class jte extends mte {
    public final u9b p0;

    public jte(u9b u9bVar, j63 j63Var) {
        this.p0 = u9bVar;
        this.g0 = j63Var;
    }

    public final void V(Canvas canvas) {
        Layout staticTextLayout = this.p0.getStaticTextLayout();
        int u0 = ave.u0(ave.xe, this.g0);
        this.o.setColor(u0);
        this.p.setColor(u0);
        g(canvas, staticTextLayout, this.u, this.v, true, true, 0.0f);
    }

    @Override
    public final void h(int i, kj2 kj2Var, boolean z) {
        kj2Var.d = this.p0.getStaticTextLayout();
        kj2Var.b = 0.0f;
        kj2Var.c = 0.0f;
        kj2Var.a = 0;
    }

    @Override
    public final int j(int i, int i2, int i3, int i4, hte hteVar, boolean z) {
        ite iteVar = (ite) hteVar;
        if (i2 < 0) {
            i2 = 1;
        }
        Layout staticTextLayout = iteVar.getStaticTextLayout();
        if (i2 > staticTextLayout.getLineBottom(staticTextLayout.getLineCount() - 1) + 0.0f) {
            i2 = (int) ((staticTextLayout.getLineBottom(staticTextLayout.getLineCount() - 1) + 0.0f) - 1.0f);
        }
        kj2 kj2Var = this.a0;
        Layout layout = (Layout) kj2Var.d;
        if (layout != null) {
            int i5 = (int) (i - kj2Var.c);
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
                    return kj2Var.a + layout.getOffsetForHorizontal(i6, i5);
                } catch (Exception e) {
                    qe4.g(e, true);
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
