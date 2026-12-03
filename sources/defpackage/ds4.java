package defpackage;

import java.util.Iterator;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class ds4 implements m7, fg9, md, rpa {
    public final FragmentContextView a;

    public ds4(FragmentContextView fragmentContextView) {
        this.a = fragmentContextView;
    }

    @Override
    public final void a(hh6 hh6Var) {
        float[] fArr = FragmentContextView.W0;
        this.a.k(hh6Var);
    }

    @Override
    public final void e(gg9 gg9Var) {
        float[] fArr = FragmentContextView.W0;
        FragmentContextView fragmentContextView = this.a;
        gg9 gg9Var2 = fragmentContextView.U0;
        float f = 1.0f - gg9Var2.a.d.c.a;
        fragmentContextView.d.setAlpha(f);
        fragmentContextView.d.setScaleX(ol.S1(0.7f, 1.0f, f));
        fragmentContextView.d.setScaleY(ol.S1(0.7f, 1.0f, f));
        Iterator it = gg9Var2.iterator();
        while (it.hasNext()) {
            va6 va6Var = (va6) it.next();
            float c = va6Var.c();
            Object obj = va6Var.a;
            float S1 = ol.S1(0.7f, 1.0f, c);
            ns4 ns4Var = (ns4) obj;
            pd5 pd5Var = ns4Var.b;
            pd5 pd5Var2 = ns4Var.b;
            pd5Var.setAlpha(va6Var.c());
            pd5Var2.setScaleX(S1);
            pd5Var2.setScaleY(S1);
        }
    }

    @Override
    public final void k(int i) {
        float[] fArr = FragmentContextView.W0;
        if (i >= 0) {
            float[] fArr2 = FragmentContextView.W0;
            if (i < 6) {
                MediaController y = MediaController.y();
                FragmentContextView fragmentContextView = this.a;
                float z = y.z(fragmentContextView.W);
                float f = fArr2[i];
                MediaController.y().n0(fragmentContextView.W, f);
                if (z != f) {
                    fragmentContextView.l(z, f, false);
                }
            }
        }
    }

    @Override
    public final void n(pd pdVar, int i) {
        FragmentContextView fragmentContextView = this.a;
        float[] fArr = FragmentContextView.W0;
        e eVar = fragmentContextView.h;
        if (eVar instanceof rl3) {
            for (int i2 = 0; i2 < 4; i2++) {
                Utilities.d.c(new zg6(ih6.f(i2), (byte) 5));
            }
            return;
        }
        ih6.f(eVar.getCurrentAccount()).k(fragmentContextView.n.a());
    }

    @Override
    public final void d() {
    }
}
