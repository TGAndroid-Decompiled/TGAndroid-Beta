package defpackage;

import java.util.Iterator;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class kr4 implements m7, mf9, ed, zoa {
    public final FragmentContextView a;

    public kr4(FragmentContextView fragmentContextView) {
        this.a = fragmentContextView;
    }

    @Override
    public final void a(ng6 ng6Var) {
        float[] fArr = FragmentContextView.W0;
        this.a.k(ng6Var);
    }

    @Override
    public final void e(nf9 nf9Var) {
        float[] fArr = FragmentContextView.W0;
        FragmentContextView fragmentContextView = this.a;
        nf9 nf9Var2 = fragmentContextView.U0;
        float f = 1.0f - nf9Var2.a.d.c.a;
        fragmentContextView.d.setAlpha(f);
        fragmentContextView.d.setScaleX(gl.S1(0.7f, 1.0f, f));
        fragmentContextView.d.setScaleY(gl.S1(0.7f, 1.0f, f));
        Iterator it = nf9Var2.iterator();
        while (it.hasNext()) {
            ca6 ca6Var = (ca6) it.next();
            float c = ca6Var.c();
            Object obj = ca6Var.a;
            float S1 = gl.S1(0.7f, 1.0f, c);
            ur4 ur4Var = (ur4) obj;
            vc5 vc5Var = ur4Var.b;
            vc5 vc5Var2 = ur4Var.b;
            vc5Var.setAlpha(ca6Var.c());
            vc5Var2.setScaleX(S1);
            vc5Var2.setScaleY(S1);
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
    public final void r(hd hdVar, int i) {
        FragmentContextView fragmentContextView = this.a;
        float[] fArr = FragmentContextView.W0;
        e eVar = fragmentContextView.h;
        if (eVar instanceof yk3) {
            for (int i2 = 0; i2 < 4; i2++) {
                Utilities.d.c(new fg6(og6.f(i2), (byte) 5));
            }
            return;
        }
        og6.f(eVar.getCurrentAccount()).k(fragmentContextView.n.a());
    }

    @Override
    public final void d() {
    }
}
