package defpackage;

import java.util.Iterator;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class gt4 implements o7, sj9, vd, jta {
    public final FragmentContextView a;

    public gt4(FragmentContextView fragmentContextView) {
        this.a = fragmentContextView;
    }

    @Override
    public final void a(yj6 yj6Var) {
        float[] fArr = FragmentContextView.W0;
        this.a.k(yj6Var);
    }

    @Override
    public final void d(tj9 tj9Var) {
        float[] fArr = FragmentContextView.W0;
        FragmentContextView fragmentContextView = this.a;
        tj9 tj9Var2 = fragmentContextView.U0;
        float f = 1.0f - tj9Var2.a.d.c.a;
        fragmentContextView.d.setAlpha(f);
        fragmentContextView.d.setScaleX(bm.U1(0.7f, 1.0f, f));
        fragmentContextView.d.setScaleY(bm.U1(0.7f, 1.0f, f));
        Iterator it = tj9Var2.iterator();
        while (it.hasNext()) {
            md6 md6Var = (md6) it.next();
            float c = md6Var.c();
            Object obj = md6Var.a;
            float U1 = bm.U1(0.7f, 1.0f, c);
            qt4 qt4Var = (qt4) obj;
            eg5 eg5Var = qt4Var.b;
            eg5 eg5Var2 = qt4Var.b;
            eg5Var.setAlpha(md6Var.c());
            eg5Var2.setScaleX(U1);
            eg5Var2.setScaleY(U1);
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
        if (eVar instanceof nm3) {
            for (int i2 = 0; i2 < 4; i2++) {
                Utilities.d.b(new qj6(zj6.f(i2), (byte) 5));
            }
            return;
        }
        zj6.f(eVar.getCurrentAccount()).k(fragmentContextView.n.a());
    }

    @Override
    public final void e() {
    }
}
