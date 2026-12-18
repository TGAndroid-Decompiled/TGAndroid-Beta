package defpackage;

import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
public final class ged implements yvc {
    public final byte a;
    public final jed b;
    public final k21 c;

    public ged(jed jedVar, k21 k21Var, byte b) {
        this.a = b;
        this.b = jedVar;
        this.c = k21Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        k21 k21Var = this.c;
        jed jedVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                k21Var.c(false);
                if (str != null) {
                    d51.b0(jedVar).f0(str, false);
                    return;
                }
                aw5 parentLayout = jedVar.getParentLayout();
                if (parentLayout == null) {
                    jedVar.finishFragment();
                    return;
                }
                ArrayList arrayList = new ArrayList(parentLayout.getFragmentStack());
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    e eVar = (e) obj2;
                    if ((eVar instanceof nfd) || (eVar instanceof red) || (eVar instanceof bgd) || (eVar instanceof jed)) {
                        ((ActionBarLayout) parentLayout).b0(eVar, false);
                    }
                }
                jedVar.finishFragment();
                return;
            default:
                k21Var.c(false);
                aw5 parentLayout2 = jedVar.getParentLayout();
                if (parentLayout2 != null) {
                    ArrayList arrayList2 = new ArrayList(parentLayout2.getFragmentStack());
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj3 = arrayList2.get(i2);
                        i2++;
                        e eVar2 = (e) obj3;
                        if ((eVar2 instanceof nfd) || (eVar2 instanceof red) || (eVar2 instanceof bgd)) {
                            ((ActionBarLayout) parentLayout2).b0(eVar2, false);
                        }
                    }
                }
                if (str != null) {
                    d51.b0(jedVar).f0(str, false);
                    return;
                }
                w41 I = d51.b0(jedVar).I(2131623990, on6.M0(2131742708, null), on6.M0(2131742706, null));
                I.j = 5000;
                I.j();
                return;
        }
    }
}
