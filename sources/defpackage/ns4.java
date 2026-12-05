package defpackage;

import java.util.Iterator;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class ns4 implements n7, lh9, nd, zqa {
    public final FragmentContextView a;

    public ns4(FragmentContextView fragmentContextView) {
        this.a = fragmentContextView;
    }

    @Override
    public final void a(th6 th6Var) {
        float[] fArr = FragmentContextView.W0;
        this.a.k(th6Var);
    }

    @Override
    public final void e(mh9 mh9Var) {
        float[] fArr = FragmentContextView.W0;
        FragmentContextView fragmentContextView = this.a;
        mh9 mh9Var2 = fragmentContextView.U0;
        float f = 1.0f - mh9Var2.a.d.c.a;
        fragmentContextView.d.setAlpha(f);
        fragmentContextView.d.setScaleX(pl.T1(0.7f, 1.0f, f));
        fragmentContextView.d.setScaleY(pl.T1(0.7f, 1.0f, f));
        Iterator it = mh9Var2.iterator();
        while (it.hasNext()) {
            hb6 hb6Var = (hb6) it.next();
            float c = hb6Var.c();
            Object obj = hb6Var.a;
            float T1 = pl.T1(0.7f, 1.0f, c);
            xs4 xs4Var = (xs4) obj;
            zd5 zd5Var = xs4Var.b;
            zd5 zd5Var2 = xs4Var.b;
            zd5Var.setAlpha(hb6Var.c());
            zd5Var2.setScaleX(T1);
            zd5Var2.setScaleY(T1);
        }
    }

    @Override
    public final void h(int i) {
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
        if (eVar instanceof rl3) {
            for (int i2 = 0; i2 < 4; i2++) {
                Utilities.d.b(new lh6(uh6.f(i2), (byte) 5));
            }
            return;
        }
        uh6.f(eVar.getCurrentAccount()).k(fragmentContextView.n.a());
    }

    @Override
    public final void d() {
    }
}
