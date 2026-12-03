package defpackage;

import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
public final class kzc implements qic {
    public final byte a;
    public final nzc b;
    public final k11 c;

    public kzc(nzc nzcVar, k11 k11Var, byte b) {
        this.a = b;
        this.b = nzcVar;
        this.c = k11Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        k11 k11Var = this.c;
        nzc nzcVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                k11Var.c(false);
                if (str != null) {
                    c41.b0(nzcVar).f0(str, false);
                    return;
                }
                so5 parentLayout = nzcVar.getParentLayout();
                if (parentLayout == null) {
                    nzcVar.finishFragment();
                    return;
                }
                ArrayList arrayList = new ArrayList(parentLayout.getFragmentStack());
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    e eVar = (e) obj2;
                    if ((eVar instanceof s0d) || (eVar instanceof vzc) || (eVar instanceof f1d) || (eVar instanceof nzc)) {
                        ((ActionBarLayout) parentLayout).c0(eVar, false);
                    }
                }
                nzcVar.finishFragment();
                return;
            default:
                k11Var.c(false);
                so5 parentLayout2 = nzcVar.getParentLayout();
                if (parentLayout2 != null) {
                    ArrayList arrayList2 = new ArrayList(parentLayout2.getFragmentStack());
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj3 = arrayList2.get(i2);
                        i2++;
                        e eVar2 = (e) obj3;
                        if ((eVar2 instanceof s0d) || (eVar2 instanceof vzc) || (eVar2 instanceof f1d)) {
                            ((ActionBarLayout) parentLayout2).c0(eVar2, false);
                        }
                    }
                }
                if (str != null) {
                    c41.b0(nzcVar).f0(str, false);
                    return;
                }
                u31 I = c41.b0(nzcVar).I(2131623990, qf6.M0(2131742825, null), qf6.M0(2131742823, null));
                I.j = 5000;
                I.j();
                return;
        }
    }
}
