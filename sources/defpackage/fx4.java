package defpackage;

import java.util.Iterator;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class fx4 implements o7, vq9, wd, i1b {
    public final FragmentContextView a;

    public fx4(FragmentContextView fragmentContextView) {
        this.a = fragmentContextView;
    }

    @Override
    public final void a(ip6 ip6Var) {
        float[] fArr = FragmentContextView.Z0;
        this.a.k(ip6Var);
    }

    @Override
    public final void e(wq9 wq9Var) {
        float[] fArr = FragmentContextView.Z0;
        FragmentContextView fragmentContextView = this.a;
        wq9 wq9Var2 = fragmentContextView.X0;
        float f = 1.0f - wq9Var2.a.d.c.a;
        fragmentContextView.d.setAlpha(f);
        fragmentContextView.d.setScaleX(cm.U1(0.7f, 1.0f, f));
        fragmentContextView.d.setScaleY(cm.U1(0.7f, 1.0f, f));
        Iterator it = wq9Var2.iterator();
        while (it.hasNext()) {
            vi6 vi6Var = (vi6) it.next();
            float c = vi6Var.c();
            Object obj = vi6Var.a;
            float U1 = cm.U1(0.7f, 1.0f, c);
            px4 px4Var = (px4) obj;
            dl5 dl5Var = px4Var.b;
            dl5 dl5Var2 = px4Var.b;
            dl5Var.setAlpha(vi6Var.c());
            dl5Var2.setScaleX(U1);
            dl5Var2.setScaleY(U1);
        }
    }

    @Override
    public final void g(int i) {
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
    public final void p(ee eeVar, int i) {
        FragmentContextView fragmentContextView = this.a;
        float[] fArr = FragmentContextView.Z0;
        e eVar = fragmentContextView.h;
        if (eVar instanceof bp3) {
            for (int i2 = 0; i2 < 4; i2++) {
                Utilities.d.b(new ap6(jp6.f(i2), (byte) 5));
            }
            return;
        }
        jp6.f(eVar.getCurrentAccount()).k(fragmentContextView.n.a());
    }

    @Override
    public final void c() {
    }
}
