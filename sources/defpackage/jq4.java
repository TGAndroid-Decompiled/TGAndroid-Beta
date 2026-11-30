package defpackage;

import java.util.Iterator;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class jq4 implements m7, ed9, ed, oma {
    public final FragmentContextView a;

    public jq4(FragmentContextView fragmentContextView) {
        this.a = fragmentContextView;
    }

    @Override
    public final void a(le6 le6Var) {
        float[] fArr = FragmentContextView.W0;
        this.a.k(le6Var);
    }

    @Override
    public final void f(fd9 fd9Var) {
        float[] fArr = FragmentContextView.W0;
        FragmentContextView fragmentContextView = this.a;
        fd9 fd9Var2 = fragmentContextView.U0;
        float f = 1.0f - fd9Var2.a.d.c.a;
        fragmentContextView.d.setAlpha(f);
        fragmentContextView.d.setScaleX(gl.S1(0.7f, 1.0f, f));
        fragmentContextView.d.setScaleY(gl.S1(0.7f, 1.0f, f));
        Iterator it = fd9Var2.iterator();
        while (it.hasNext()) {
            b86 b86Var = (b86) it.next();
            float c = b86Var.c();
            Object obj = b86Var.a;
            float S1 = gl.S1(0.7f, 1.0f, c);
            tq4 tq4Var = (tq4) obj;
            ta5 ta5Var = tq4Var.b;
            ta5 ta5Var2 = tq4Var.b;
            ta5Var.setAlpha(b86Var.c());
            ta5Var2.setScaleX(S1);
            ta5Var2.setScaleY(S1);
        }
    }

    @Override
    public final void g(int i) {
        float[] fArr = FragmentContextView.W0;
        if (i >= 0) {
            float[] fArr2 = FragmentContextView.W0;
            if (i < 6) {
                MediaController z = MediaController.z();
                FragmentContextView fragmentContextView = this.a;
                float A = z.A(fragmentContextView.W);
                float f = fArr2[i];
                MediaController.z().p0(fragmentContextView.W, f);
                if (A != f) {
                    fragmentContextView.l(A, f, false);
                }
            }
        }
    }

    @Override
    public final void w(hd hdVar, int i) {
        FragmentContextView fragmentContextView = this.a;
        float[] fArr = FragmentContextView.W0;
        e eVar = fragmentContextView.h;
        if (eVar instanceof dk3) {
            for (int i2 = 0; i2 < 4; i2++) {
                Utilities.d.c(new de6(me6.f(i2), (byte) 5));
            }
            return;
        }
        me6.f(eVar.getCurrentAccount()).k(fragmentContextView.n.a());
    }

    @Override
    public final void c() {
    }
}
