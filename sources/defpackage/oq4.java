package defpackage;

import java.util.Iterator;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class oq4 implements m7, le9, fd, vna {
    public final FragmentContextView a;

    public oq4(FragmentContextView fragmentContextView) {
        this.a = fragmentContextView;
    }

    @Override
    public final void a(qf6 qf6Var) {
        float[] fArr = FragmentContextView.W0;
        this.a.k(qf6Var);
    }

    @Override
    public final void e(me9 me9Var) {
        float[] fArr = FragmentContextView.W0;
        FragmentContextView fragmentContextView = this.a;
        me9 me9Var2 = fragmentContextView.U0;
        float f = 1.0f - me9Var2.a.d.c.a;
        fragmentContextView.d.setAlpha(f);
        fragmentContextView.d.setScaleX(hl.S1(0.7f, 1.0f, f));
        fragmentContextView.d.setScaleY(hl.S1(0.7f, 1.0f, f));
        Iterator it = me9Var2.iterator();
        while (it.hasNext()) {
            e96 e96Var = (e96) it.next();
            float c = e96Var.c();
            Object obj = e96Var.a;
            float S1 = hl.S1(0.7f, 1.0f, c);
            yq4 yq4Var = (yq4) obj;
            yb5 yb5Var = yq4Var.b;
            yb5 yb5Var2 = yq4Var.b;
            yb5Var.setAlpha(e96Var.c());
            yb5Var2.setScaleX(S1);
            yb5Var2.setScaleY(S1);
        }
    }

    @Override
    public final void m(int i) {
        float[] fArr = FragmentContextView.W0;
        if (i >= 0) {
            float[] fArr2 = FragmentContextView.W0;
            if (i < 6) {
                MediaController z = MediaController.z();
                FragmentContextView fragmentContextView = this.a;
                float A = z.A(fragmentContextView.W);
                float f = fArr2[i];
                MediaController.z().o0(fragmentContextView.W, f);
                if (A != f) {
                    fragmentContextView.l(A, f, false);
                }
            }
        }
    }

    @Override
    public final void u(id idVar, int i) {
        FragmentContextView fragmentContextView = this.a;
        float[] fArr = FragmentContextView.W0;
        e eVar = fragmentContextView.h;
        if (eVar instanceof gk3) {
            for (int i2 = 0; i2 < 4; i2++) {
                Utilities.d.c(new if6(rf6.f(i2), (byte) 5));
            }
            return;
        }
        rf6.f(eVar.getCurrentAccount()).k(fragmentContextView.n.a());
    }

    @Override
    public final void c() {
    }
}
