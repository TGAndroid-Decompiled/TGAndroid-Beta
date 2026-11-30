package defpackage;

import android.graphics.Canvas;
import android.text.Layout;
public class hqb extends kqb {
    public final bbb p0;

    public hqb(bbb bbbVar, j63 j63Var) {
        this.p0 = bbbVar;
        this.g0 = j63Var;
    }

    public final void V(Canvas canvas) {
        Layout staticTextLayout = this.p0.getStaticTextLayout();
        int v0 = xrb.v0(xrb.De, this.g0);
        this.o.setColor(v0);
        this.p.setColor(v0);
        g(canvas, staticTextLayout, this.u, this.v, true, true, 0.0f);
    }

    @Override
    public final void h(int i, mj2 mj2Var, boolean z) {
        mj2Var.d = this.p0.getStaticTextLayout();
        mj2Var.b = 0.0f;
        mj2Var.c = 0.0f;
        mj2Var.a = 0;
    }

    @Override
    public final int j(int i, int i2, int i3, int i4, fqb fqbVar, boolean z) {
        gqb gqbVar = (gqb) fqbVar;
        if (i2 < 0) {
            i2 = 1;
        }
        Layout staticTextLayout = gqbVar.getStaticTextLayout();
        if (i2 > staticTextLayout.getLineBottom(staticTextLayout.getLineCount() - 1) + 0.0f) {
            i2 = (int) ((staticTextLayout.getLineBottom(staticTextLayout.getLineCount() - 1) + 0.0f) - 1.0f);
        }
        mj2 mj2Var = this.a0;
        Layout layout = (Layout) mj2Var.d;
        if (layout != null) {
            int i5 = (int) (i - mj2Var.c);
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
                    return mj2Var.a + layout.getOffsetForHorizontal(i6, i5);
                } catch (Exception e) {
                    ed4.g(e, true);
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
