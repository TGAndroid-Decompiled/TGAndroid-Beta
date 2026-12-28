package defpackage;

import android.graphics.Canvas;
import android.text.Layout;
public class lhe extends ohe {
    public final ffb p0;

    public lhe(ffb ffbVar, x73 x73Var) {
        this.p0 = ffbVar;
        this.g0 = x73Var;
    }

    public final void V(Canvas canvas) {
        Layout staticTextLayout = this.p0.getStaticTextLayout();
        int u0 = aje.u0(aje.xe, this.g0);
        this.o.setColor(u0);
        this.p.setColor(u0);
        g(canvas, staticTextLayout, this.u, this.v, true, true, 0.0f);
    }

    @Override
    public final void h(int i, vk2 vk2Var, boolean z) {
        vk2Var.d = this.p0.getStaticTextLayout();
        vk2Var.b = 0.0f;
        vk2Var.c = 0.0f;
        vk2Var.a = 0;
    }

    @Override
    public final int j(int i, int i2, int i3, int i4, jhe jheVar, boolean z) {
        khe kheVar = (khe) jheVar;
        if (i2 < 0) {
            i2 = 1;
        }
        Layout staticTextLayout = kheVar.getStaticTextLayout();
        if (i2 > staticTextLayout.getLineBottom(staticTextLayout.getLineCount() - 1) + 0.0f) {
            i2 = (int) ((staticTextLayout.getLineBottom(staticTextLayout.getLineCount() - 1) + 0.0f) - 1.0f);
        }
        vk2 vk2Var = this.a0;
        Layout layout = (Layout) vk2Var.d;
        if (layout != null) {
            int i5 = (int) (i - vk2Var.c);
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
                    return vk2Var.a + layout.getOffsetForHorizontal(i6, i5);
                } catch (Exception e) {
                    tg4.g(e, true);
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
