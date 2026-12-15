package defpackage;

import java.util.Iterator;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class jt4 implements o7, yj9, vd, pta {
    public final FragmentContextView a;

    public jt4(FragmentContextView fragmentContextView) {
        this.a = fragmentContextView;
    }

    @Override
    public final void a(dk6 dk6Var) {
        float[] fArr = FragmentContextView.W0;
        this.a.k(dk6Var);
    }

    @Override
    public final void d(zj9 zj9Var) {
        float[] fArr = FragmentContextView.W0;
        FragmentContextView fragmentContextView = this.a;
        zj9 zj9Var2 = fragmentContextView.U0;
        float f = 1.0f - zj9Var2.a.d.c.a;
        fragmentContextView.d.setAlpha(f);
        fragmentContextView.d.setScaleX(bm.U1(0.7f, 1.0f, f));
        fragmentContextView.d.setScaleY(bm.U1(0.7f, 1.0f, f));
        Iterator it = zj9Var2.iterator();
        while (it.hasNext()) {
            rd6 rd6Var = (rd6) it.next();
            float c = rd6Var.c();
            Object obj = rd6Var.a;
            float U1 = bm.U1(0.7f, 1.0f, c);
            tt4 tt4Var = (tt4) obj;
            jg5 jg5Var = tt4Var.b;
            jg5 jg5Var2 = tt4Var.b;
            jg5Var.setAlpha(rd6Var.c());
            jg5Var2.setScaleX(U1);
            jg5Var2.setScaleY(U1);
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
                Utilities.d.b(new vj6(ek6.f(i2), (byte) 5));
            }
            return;
        }
        ek6.f(eVar.getCurrentAccount()).k(fragmentContextView.n.a());
    }

    @Override
    public final void e() {
    }
}
