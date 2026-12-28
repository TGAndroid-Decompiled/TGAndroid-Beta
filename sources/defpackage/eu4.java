package defpackage;

import java.util.Iterator;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class eu4 implements m7, dj9, re, qra {
    public final FragmentContextView a;

    public eu4(FragmentContextView fragmentContextView) {
        this.a = fragmentContextView;
    }

    @Override
    public final void a(dk6 dk6Var) {
        float[] fArr = FragmentContextView.Z0;
        this.a.k(dk6Var);
    }

    @Override
    public final void g(ej9 ej9Var) {
        float[] fArr = FragmentContextView.Z0;
        FragmentContextView fragmentContextView = this.a;
        ej9 ej9Var2 = fragmentContextView.X0;
        float f = 1.0f - ej9Var2.a.d.c.a;
        fragmentContextView.d.setAlpha(f);
        fragmentContextView.d.setScaleX(nm.V1(0.7f, 1.0f, f));
        fragmentContextView.d.setScaleY(nm.V1(0.7f, 1.0f, f));
        Iterator it = ej9Var2.iterator();
        while (it.hasNext()) {
            td6 td6Var = (td6) it.next();
            float c = td6Var.c();
            Object obj = td6Var.a;
            float V1 = nm.V1(0.7f, 1.0f, c);
            nu4 nu4Var = (nu4) obj;
            xg5 xg5Var = nu4Var.b;
            xg5 xg5Var2 = nu4Var.b;
            xg5Var.setAlpha(td6Var.c());
            xg5Var2.setScaleX(V1);
            xg5Var2.setScaleY(V1);
        }
    }

    @Override
    public final void h(int i) {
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
    public final void u(ze zeVar, int i) {
        FragmentContextView fragmentContextView = this.a;
        float[] fArr = FragmentContextView.Z0;
        e eVar = fragmentContextView.h;
        if (eVar instanceof zm3) {
            for (int i2 = 0; i2 < 4; i2++) {
                Utilities.d.b(new vj6(ek6.f(i2), (byte) 5));
            }
            return;
        }
        ek6.f(eVar.getCurrentAccount()).k(fragmentContextView.n.a());
    }

    @Override
    public final void b() {
    }
}
