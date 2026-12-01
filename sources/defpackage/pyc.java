package defpackage;

import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
public final class pyc implements vhc {
    public final byte a;
    public final syc b;
    public final x01 c;

    public pyc(syc sycVar, x01 x01Var, byte b) {
        this.a = b;
        this.b = sycVar;
        this.c = x01Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        x01 x01Var = this.c;
        syc sycVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                x01Var.c(false);
                if (str != null) {
                    p31.b0(sycVar).f0(str, false);
                    return;
                }
                wn5 parentLayout = sycVar.getParentLayout();
                if (parentLayout == null) {
                    sycVar.finishFragment();
                    return;
                }
                ArrayList arrayList = new ArrayList(parentLayout.getFragmentStack());
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    e eVar = (e) obj2;
                    if ((eVar instanceof xzc) || (eVar instanceof azc) || (eVar instanceof k0d) || (eVar instanceof syc)) {
                        ((ActionBarLayout) parentLayout).c0(eVar, false);
                    }
                }
                sycVar.finishFragment();
                return;
            default:
                x01Var.c(false);
                wn5 parentLayout2 = sycVar.getParentLayout();
                if (parentLayout2 != null) {
                    ArrayList arrayList2 = new ArrayList(parentLayout2.getFragmentStack());
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj3 = arrayList2.get(i2);
                        i2++;
                        e eVar2 = (e) obj3;
                        if ((eVar2 instanceof xzc) || (eVar2 instanceof azc) || (eVar2 instanceof k0d)) {
                            ((ActionBarLayout) parentLayout2).c0(eVar2, false);
                        }
                    }
                }
                if (str != null) {
                    p31.b0(sycVar).f0(str, false);
                    return;
                }
                h31 I = p31.b0(sycVar).I(2131623990, ue6.M0(2131742832, null), ue6.M0(2131742830, null));
                I.j = 5000;
                I.j();
                return;
        }
    }
}
