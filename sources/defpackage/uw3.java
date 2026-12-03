package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class uw3 extends gy5 {
    public boolean e;
    public final ww3 f;

    public uw3(ww3 ww3Var) {
        this.f = ww3Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, pd9 pd9Var) {
        super.a(recyclerView, pd9Var);
        pd9Var.a.setPressed(false);
    }

    @Override
    public final boolean o(RecyclerView recyclerView, pd9 pd9Var, pd9 pd9Var2) {
        boolean z;
        boolean z2 = false;
        if (pd9Var.f != pd9Var2.f) {
            return false;
        }
        int b = pd9Var.b();
        int b2 = pd9Var2.b();
        ww3 ww3Var = this.f;
        tw3 tw3Var = ww3Var.a;
        ww3 ww3Var2 = tw3Var.f;
        int i = ww3Var2.n;
        ArrayList arrayList = ww3Var2.e;
        int i2 = b - i;
        int i3 = b2 - i;
        int i4 = ww3Var2.r - i;
        if (i2 >= 0 && i3 >= 0 && i2 < i4 && i3 < i4) {
            arrayList.set(i2, (Long) arrayList.get(i3));
            arrayList.set(i3, (Long) arrayList.get(i2));
            tw3Var.j(b, b2);
            wg5 wg5Var = (wg5) pd9Var.a;
            if (b2 != ww3Var.r - 1) {
                z = true;
            } else {
                z = false;
            }
            wg5Var.setDrawDivider(z);
            wg5 wg5Var2 = (wg5) pd9Var2.a;
            if (b != ww3Var.r - 1) {
                z2 = true;
            }
            wg5Var2.setDrawDivider(z2);
            this.e = true;
        }
        return true;
    }

    @Override
    public final void q(pd9 pd9Var, int i) {
        ww3 ww3Var = this.f;
        if (i != 0) {
            ww3Var.b.M0(false);
            pd9Var.a.setPressed(true);
        } else if (this.e) {
            vw3 vw3Var = ww3Var.f;
            if (vw3Var != null) {
                vw3Var.a();
            }
            this.e = false;
        }
    }
}
