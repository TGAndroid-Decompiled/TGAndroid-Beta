package defpackage;

import java.util.Iterator;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class it4 implements o7, vj9, vd, mta {
    public final FragmentContextView a;

    public it4(FragmentContextView fragmentContextView) {
        this.a = fragmentContextView;
    }

    @Override
    public final void a(ak6 ak6Var) {
        float[] fArr = FragmentContextView.W0;
        this.a.k(ak6Var);
    }

    @Override
    public final void d(wj9 wj9Var) {
        float[] fArr = FragmentContextView.W0;
        FragmentContextView fragmentContextView = this.a;
        wj9 wj9Var2 = fragmentContextView.U0;
        float f = 1.0f - wj9Var2.a.d.c.a;
        fragmentContextView.d.setAlpha(f);
        fragmentContextView.d.setScaleX(bm.U1(0.7f, 1.0f, f));
        fragmentContextView.d.setScaleY(bm.U1(0.7f, 1.0f, f));
        Iterator it = wj9Var2.iterator();
        while (it.hasNext()) {
            od6 od6Var = (od6) it.next();
            float c = od6Var.c();
            Object obj = od6Var.a;
            float U1 = bm.U1(0.7f, 1.0f, c);
            st4 st4Var = (st4) obj;
            gg5 gg5Var = st4Var.b;
            gg5 gg5Var2 = st4Var.b;
            gg5Var.setAlpha(od6Var.c());
            gg5Var2.setScaleX(U1);
            gg5Var2.setScaleY(U1);
        }
    }

    @Override
    public final void l(int i) {
        float[] fArr = FragmentContextView.W0;
        if (i >= 0) {
            float[] fArr2 = FragmentContextView.W0;
            if (i < 6) {
                MediaController y = MediaController.y();
                FragmentContextView fragmentContextView = this.a;
                float z = y.z(fragmentContextView.W);
                float f = fArr2[i];
                MediaController.y().k0(fragmentContextView.W, f);
                if (z != f) {
                    fragmentContextView.l(z, f, false);
                }
            }
        }
    }

    @Override
    public final void o(de deVar, int i) {
        FragmentContextView fragmentContextView = this.a;
        float[] fArr = FragmentContextView.W0;
        e eVar = fragmentContextView.h;
        if (eVar instanceof om3) {
            for (int i2 = 0; i2 < 4; i2++) {
                Utilities.d.b(new sj6(bk6.f(i2), (byte) 5));
            }
            return;
        }
        bk6.f(eVar.getCurrentAccount()).k(fragmentContextView.n.a());
    }

    @Override
    public final void e() {
    }
}
