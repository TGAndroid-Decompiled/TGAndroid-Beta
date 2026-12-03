package defpackage;

import java.util.Iterator;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class fs4 implements m7, gg9, nd, spa {
    public final FragmentContextView a;

    public fs4(FragmentContextView fragmentContextView) {
        this.a = fragmentContextView;
    }

    @Override
    public final void a(jh6 jh6Var) {
        float[] fArr = FragmentContextView.W0;
        this.a.k(jh6Var);
    }

    @Override
    public final void e(hg9 hg9Var) {
        float[] fArr = FragmentContextView.W0;
        FragmentContextView fragmentContextView = this.a;
        hg9 hg9Var2 = fragmentContextView.U0;
        float f = 1.0f - hg9Var2.a.d.c.a;
        fragmentContextView.d.setAlpha(f);
        fragmentContextView.d.setScaleX(pl.T1(0.7f, 1.0f, f));
        fragmentContextView.d.setScaleY(pl.T1(0.7f, 1.0f, f));
        Iterator it = hg9Var2.iterator();
        while (it.hasNext()) {
            xa6 xa6Var = (xa6) it.next();
            float c = xa6Var.c();
            Object obj = xa6Var.a;
            float T1 = pl.T1(0.7f, 1.0f, c);
            ps4 ps4Var = (ps4) obj;
            rd5 rd5Var = ps4Var.b;
            rd5 rd5Var2 = ps4Var.b;
            rd5Var.setAlpha(xa6Var.c());
            rd5Var2.setScaleX(T1);
            rd5Var2.setScaleY(T1);
        }
    }

    @Override
    public final void k(int i) {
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
    public final void n(qd qdVar, int i) {
        FragmentContextView fragmentContextView = this.a;
        float[] fArr = FragmentContextView.W0;
        e eVar = fragmentContextView.h;
        if (eVar instanceof sl3) {
            for (int i2 = 0; i2 < 4; i2++) {
                Utilities.d.b(new bh6(kh6.f(i2), (byte) 5));
            }
            return;
        }
        kh6.f(eVar.getCurrentAccount()).k(fragmentContextView.n.a());
    }

    @Override
    public final void d() {
    }
}
