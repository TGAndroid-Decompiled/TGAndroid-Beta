package defpackage;

import java.util.Iterator;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class oq4 implements m7, od9, fe, xma {
    public final FragmentContextView a;

    public oq4(FragmentContextView fragmentContextView) {
        this.a = fragmentContextView;
    }

    @Override
    public final void a(gf6 gf6Var) {
        float[] fArr = FragmentContextView.W0;
        this.a.k(gf6Var);
    }

    @Override
    public final void f(pd9 pd9Var) {
        float[] fArr = FragmentContextView.W0;
        FragmentContextView fragmentContextView = this.a;
        pd9 pd9Var2 = fragmentContextView.U0;
        float f = 1.0f - pd9Var2.a.d.c.a;
        fragmentContextView.d.setAlpha(f);
        fragmentContextView.d.setScaleX(hm.R1(0.7f, 1.0f, f));
        fragmentContextView.d.setScaleY(hm.R1(0.7f, 1.0f, f));
        Iterator it = pd9Var2.iterator();
        while (it.hasNext()) {
            w86 w86Var = (w86) it.next();
            float c = w86Var.c();
            Object obj = w86Var.a;
            float R1 = hm.R1(0.7f, 1.0f, c);
            yq4 yq4Var = (yq4) obj;
            pb5 pb5Var = yq4Var.b;
            pb5 pb5Var2 = yq4Var.b;
            pb5Var.setAlpha(w86Var.c());
            pb5Var2.setScaleX(R1);
            pb5Var2.setScaleY(R1);
        }
    }

    @Override
    public final void j(int i) {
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
    public final void v(ie ieVar, int i) {
        FragmentContextView fragmentContextView = this.a;
        float[] fArr = FragmentContextView.W0;
        e eVar = fragmentContextView.h;
        if (eVar instanceof bl3) {
            for (int i2 = 0; i2 < 4; i2++) {
                Utilities.d.c(new ye6(hf6.f(i2), (byte) 5));
            }
            return;
        }
        hf6.f(eVar.getCurrentAccount()).k(fragmentContextView.n.a());
    }

    @Override
    public final void c() {
    }
}
