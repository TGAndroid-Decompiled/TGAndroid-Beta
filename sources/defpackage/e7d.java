package defpackage;

import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
public final class e7d implements cqc {
    public final byte a;
    public final h7d b;
    public final r11 c;

    public e7d(h7d h7dVar, r11 r11Var, byte b) {
        this.a = b;
        this.b = h7dVar;
        this.c = r11Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        r11 r11Var = this.c;
        h7d h7dVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                r11Var.c(false);
                if (str != null) {
                    j41.b0(h7dVar).f0(str, false);
                    return;
                }
                tr5 parentLayout = h7dVar.getParentLayout();
                if (parentLayout == null) {
                    h7dVar.finishFragment();
                    return;
                }
                ArrayList arrayList = new ArrayList(parentLayout.getFragmentStack());
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    e eVar = (e) obj2;
                    if ((eVar instanceof m8d) || (eVar instanceof o7d) || (eVar instanceof a9d) || (eVar instanceof h7d)) {
                        ((ActionBarLayout) parentLayout).b0(eVar, false);
                    }
                }
                h7dVar.finishFragment();
                return;
            default:
                r11Var.c(false);
                tr5 parentLayout2 = h7dVar.getParentLayout();
                if (parentLayout2 != null) {
                    ArrayList arrayList2 = new ArrayList(parentLayout2.getFragmentStack());
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj3 = arrayList2.get(i2);
                        i2++;
                        e eVar2 = (e) obj3;
                        if ((eVar2 instanceof m8d) || (eVar2 instanceof o7d) || (eVar2 instanceof a9d)) {
                            ((ActionBarLayout) parentLayout2).b0(eVar2, false);
                        }
                    }
                }
                if (str != null) {
                    j41.b0(h7dVar).f0(str, false);
                    return;
                }
                b41 I = j41.b0(h7dVar).I(2131623990, wi6.M0(2131742663, null), wi6.M0(2131742661, null));
                I.j = 5000;
                I.j();
                return;
        }
    }
}
