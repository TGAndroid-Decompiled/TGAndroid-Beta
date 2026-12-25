package defpackage;

import java.util.Iterator;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class hy4 implements o7, nr9, we, w1b {
    public final FragmentContextView a;

    public hy4(FragmentContextView fragmentContextView) {
        this.a = fragmentContextView;
    }

    @Override
    public final void a(oq6 oq6Var) {
        float[] fArr = FragmentContextView.Z0;
        this.a.k(oq6Var);
    }

    @Override
    public final void e(or9 or9Var) {
        float[] fArr = FragmentContextView.Z0;
        FragmentContextView fragmentContextView = this.a;
        or9 or9Var2 = fragmentContextView.X0;
        float f = 1.0f - or9Var2.a.d.c.a;
        fragmentContextView.d.setAlpha(f);
        fragmentContextView.d.setScaleX(cn.V1(0.7f, 1.0f, f));
        fragmentContextView.d.setScaleY(cn.V1(0.7f, 1.0f, f));
        Iterator it = or9Var2.iterator();
        while (it.hasNext()) {
            ck6 ck6Var = (ck6) it.next();
            float c = ck6Var.c();
            Object obj = ck6Var.a;
            float V1 = cn.V1(0.7f, 1.0f, c);
            ry4 ry4Var = (ry4) obj;
            gm5 gm5Var = ry4Var.b;
            gm5 gm5Var2 = ry4Var.b;
            gm5Var.setAlpha(ck6Var.c());
            gm5Var2.setScaleX(V1);
            gm5Var2.setScaleY(V1);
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
    public final void y(ef efVar, int i) {
        FragmentContextView fragmentContextView = this.a;
        float[] fArr = FragmentContextView.Z0;
        e eVar = fragmentContextView.h;
        if (eVar instanceof eq3) {
            for (int i2 = 0; i2 < 4; i2++) {
                Utilities.d.b(new gq6(pq6.f(i2), (byte) 5));
            }
            return;
        }
        pq6.f(eVar.getCurrentAccount()).k(fragmentContextView.n.a());
    }

    @Override
    public final void c() {
    }
}
