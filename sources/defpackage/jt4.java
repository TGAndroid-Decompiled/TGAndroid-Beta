package defpackage;

import java.util.Iterator;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class jt4 implements o7, tl9, vd, gva {
    public final FragmentContextView a;

    public jt4(FragmentContextView fragmentContextView) {
        this.a = fragmentContextView;
    }

    @Override
    public final void c(pk6 pk6Var) {
        float[] fArr = FragmentContextView.W0;
        this.a.k(pk6Var);
    }

    @Override
    public final void d(ul9 ul9Var) {
        float[] fArr = FragmentContextView.W0;
        FragmentContextView fragmentContextView = this.a;
        ul9 ul9Var2 = fragmentContextView.U0;
        float f = 1.0f - ul9Var2.a.d.c.a;
        fragmentContextView.d.setAlpha(f);
        fragmentContextView.d.setScaleX(bm.V1(0.7f, 1.0f, f));
        fragmentContextView.d.setScaleY(bm.V1(0.7f, 1.0f, f));
        Iterator it = ul9Var2.iterator();
        while (it.hasNext()) {
            de6 de6Var = (de6) it.next();
            float c = de6Var.c();
            Object obj = de6Var.a;
            float V1 = bm.V1(0.7f, 1.0f, c);
            tt4 tt4Var = (tt4) obj;
            vg5 vg5Var = tt4Var.b;
            vg5 vg5Var2 = tt4Var.b;
            vg5Var.setAlpha(de6Var.c());
            vg5Var2.setScaleX(V1);
            vg5Var2.setScaleY(V1);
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
                MediaController.y().k0(fragmentContextView.W, f);
                if (z != f) {
                    fragmentContextView.l(z, f, false);
                }
            }
        }
    }

    @Override
    public final void u(de deVar, int i) {
        FragmentContextView fragmentContextView = this.a;
        float[] fArr = FragmentContextView.W0;
        e eVar = fragmentContextView.h;
        if (eVar instanceof om3) {
            for (int i2 = 0; i2 < 4; i2++) {
                Utilities.d.b(new hk6(qk6.f(i2), (byte) 5));
            }
            return;
        }
        qk6.f(eVar.getCurrentAccount()).k(fragmentContextView.n.a());
    }

    @Override
    public final void a() {
    }
}
