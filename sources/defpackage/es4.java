package defpackage;

import java.util.Iterator;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class es4 implements m7, gg9, md, spa {
    public final FragmentContextView a;

    public es4(FragmentContextView fragmentContextView) {
        this.a = fragmentContextView;
    }

    @Override
    public final void a(ih6 ih6Var) {
        float[] fArr = FragmentContextView.W0;
        this.a.k(ih6Var);
    }

    @Override
    public final void e(hg9 hg9Var) {
        float[] fArr = FragmentContextView.W0;
        FragmentContextView fragmentContextView = this.a;
        hg9 hg9Var2 = fragmentContextView.U0;
        float f = 1.0f - hg9Var2.a.d.c.a;
        fragmentContextView.d.setAlpha(f);
        fragmentContextView.d.setScaleX(ol.S1(0.7f, 1.0f, f));
        fragmentContextView.d.setScaleY(ol.S1(0.7f, 1.0f, f));
        Iterator it = hg9Var2.iterator();
        while (it.hasNext()) {
            wa6 wa6Var = (wa6) it.next();
            float c = wa6Var.c();
            Object obj = wa6Var.a;
            float S1 = ol.S1(0.7f, 1.0f, c);
            os4 os4Var = (os4) obj;
            qd5 qd5Var = os4Var.b;
            qd5 qd5Var2 = os4Var.b;
            qd5Var.setAlpha(wa6Var.c());
            qd5Var2.setScaleX(S1);
            qd5Var2.setScaleY(S1);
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
                Utilities.d.c(new ah6(jh6.f(i2), (byte) 5));
            }
            return;
        }
        jh6.f(eVar.getCurrentAccount()).k(fragmentContextView.n.a());
    }

    @Override
    public final void d() {
    }
}
