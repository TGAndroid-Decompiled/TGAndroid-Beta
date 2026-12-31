package defpackage;

import java.util.Iterator;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class rr4 implements o7, kf9, te, rma {
    public final FragmentContextView a;

    public rr4(FragmentContextView fragmentContextView) {
        this.a = fragmentContextView;
    }

    @Override
    public final void b(hh6 hh6Var) {
        float[] fArr = FragmentContextView.Z0;
        this.a.k(hh6Var);
    }

    @Override
    public final void g(lf9 lf9Var) {
        float[] fArr = FragmentContextView.Z0;
        FragmentContextView fragmentContextView = this.a;
        lf9 lf9Var2 = fragmentContextView.X0;
        float f = 1.0f - lf9Var2.a.d.c.a;
        fragmentContextView.d.setAlpha(f);
        fragmentContextView.d.setScaleX(pm.V1(0.7f, 1.0f, f));
        fragmentContextView.d.setScaleY(pm.V1(0.7f, 1.0f, f));
        Iterator it = lf9Var2.iterator();
        while (it.hasNext()) {
            ja6 ja6Var = (ja6) it.next();
            float c = ja6Var.c();
            Object obj = ja6Var.a;
            float V1 = pm.V1(0.7f, 1.0f, c);
            as4 as4Var = (as4) obj;
            ce5 ce5Var = as4Var.b;
            ce5 ce5Var2 = as4Var.b;
            ce5Var.setAlpha(ja6Var.c());
            ce5Var2.setScaleX(V1);
            ce5Var2.setScaleY(V1);
        }
    }

    @Override
    public final void l(int i) {
        float[] fArr = FragmentContextView.Z0;
        if (i >= 0) {
            float[] fArr2 = FragmentContextView.Z0;
            if (i < 6) {
                MediaController x = MediaController.x();
                FragmentContextView fragmentContextView = this.a;
                float y = x.y(fragmentContextView.c0);
                float f = fArr2[i];
                MediaController.x().k0(fragmentContextView.c0, f);
                if (y != f) {
                    fragmentContextView.l(y, f, false);
                }
            }
        }
    }

    @Override
    public final void q(bf bfVar, int i) {
        FragmentContextView fragmentContextView = this.a;
        float[] fArr = FragmentContextView.Z0;
        e eVar = fragmentContextView.h;
        if (eVar instanceof jl3) {
            for (int i2 = 0; i2 < 4; i2++) {
                Utilities.d.b(new ah6(ih6.f(i2), (byte) 5));
            }
            return;
        }
        ih6.f(eVar.getCurrentAccount()).k(fragmentContextView.n.a());
    }

    @Override
    public final void a() {
    }
}
