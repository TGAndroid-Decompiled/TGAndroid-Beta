package defpackage;

import java.util.Iterator;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class ts4 implements o7, qi9, ud, asa {
    public final FragmentContextView a;

    public ts4(FragmentContextView fragmentContextView) {
        this.a = fragmentContextView;
    }

    @Override
    public final void e(cj6 cj6Var) {
        float[] fArr = FragmentContextView.W0;
        this.a.k(cj6Var);
    }

    @Override
    public final void h(ri9 ri9Var) {
        float[] fArr = FragmentContextView.W0;
        FragmentContextView fragmentContextView = this.a;
        ri9 ri9Var2 = fragmentContextView.U0;
        float f = 1.0f - ri9Var2.a.d.c.a;
        fragmentContextView.d.setAlpha(f);
        fragmentContextView.d.setScaleX(am.U1(0.7f, 1.0f, f));
        fragmentContextView.d.setScaleY(am.U1(0.7f, 1.0f, f));
        Iterator it = ri9Var2.iterator();
        while (it.hasNext()) {
            qc6 qc6Var = (qc6) it.next();
            float c = qc6Var.c();
            Object obj = qc6Var.a;
            float U1 = am.U1(0.7f, 1.0f, c);
            dt4 dt4Var = (dt4) obj;
            jf5 jf5Var = dt4Var.b;
            jf5 jf5Var2 = dt4Var.b;
            jf5Var.setAlpha(qc6Var.c());
            jf5Var2.setScaleX(U1);
            jf5Var2.setScaleY(U1);
        }
    }

    @Override
    public final void j(int i) {
        float[] fArr = FragmentContextView.W0;
        if (i >= 0) {
            float[] fArr2 = FragmentContextView.W0;
            if (i < 6) {
                MediaController y = MediaController.y();
                FragmentContextView fragmentContextView = this.a;
                float z = y.z(fragmentContextView.W);
                float f = fArr2[i];
                MediaController.y().l0(fragmentContextView.W, f);
                if (z != f) {
                    fragmentContextView.l(z, f, false);
                }
            }
        }
    }

    @Override
    public final void p(ce ceVar, int i) {
        FragmentContextView fragmentContextView = this.a;
        float[] fArr = FragmentContextView.W0;
        e eVar = fragmentContextView.h;
        if (eVar instanceof am3) {
            for (int i2 = 0; i2 < 4; i2++) {
                Utilities.d.b(new ui6(dj6.f(i2), (byte) 5));
            }
            return;
        }
        dj6.f(eVar.getCurrentAccount()).k(fragmentContextView.n.a());
    }

    @Override
    public final void a() {
    }
}
