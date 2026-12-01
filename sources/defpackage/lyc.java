package defpackage;

import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
public final class lyc implements phc {
    public final byte a;
    public final oyc b;
    public final x01 c;

    public lyc(oyc oycVar, x01 x01Var, byte b) {
        this.a = b;
        this.b = oycVar;
        this.c = x01Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        x01 x01Var = this.c;
        oyc oycVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                x01Var.c(false);
                if (str != null) {
                    p31.b0(oycVar).f0(str, false);
                    return;
                }
                wn5 parentLayout = oycVar.getParentLayout();
                if (parentLayout == null) {
                    oycVar.finishFragment();
                    return;
                }
                ArrayList arrayList = new ArrayList(parentLayout.getFragmentStack());
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    e eVar = (e) obj2;
                    if ((eVar instanceof szc) || (eVar instanceof vyc) || (eVar instanceof g0d) || (eVar instanceof oyc)) {
                        ((ActionBarLayout) parentLayout).c0(eVar, false);
                    }
                }
                oycVar.finishFragment();
                return;
            default:
                x01Var.c(false);
                wn5 parentLayout2 = oycVar.getParentLayout();
                if (parentLayout2 != null) {
                    ArrayList arrayList2 = new ArrayList(parentLayout2.getFragmentStack());
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj3 = arrayList2.get(i2);
                        i2++;
                        e eVar2 = (e) obj3;
                        if ((eVar2 instanceof szc) || (eVar2 instanceof vyc) || (eVar2 instanceof g0d)) {
                            ((ActionBarLayout) parentLayout2).c0(eVar2, false);
                        }
                    }
                }
                if (str != null) {
                    p31.b0(oycVar).f0(str, false);
                    return;
                }
                h31 I = p31.b0(oycVar).I(2131623990, ue6.M0(2131742834, null), ue6.M0(2131742832, null));
                I.j = 5000;
                I.j();
                return;
        }
    }
}
