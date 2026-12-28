package defpackage;

import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
public final class pqf implements d8f {
    public final byte a;
    public final sqf b;
    public final d21 c;

    public pqf(sqf sqfVar, d21 d21Var, byte b) {
        this.a = b;
        this.b = sqfVar;
        this.c = d21Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        d21 d21Var = this.c;
        sqf sqfVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                d21Var.c(false);
                if (str != null) {
                    u41.b0(sqfVar).f0(str, false);
                    return;
                }
                jr5 parentLayout = sqfVar.getParentLayout();
                if (parentLayout == null) {
                    sqfVar.finishFragment();
                    return;
                }
                ArrayList arrayList = new ArrayList(parentLayout.getFragmentStack());
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    e eVar = (e) obj2;
                    if ((eVar instanceof wrf) || (eVar instanceof zqf) || (eVar instanceof jsf) || (eVar instanceof sqf)) {
                        ((ActionBarLayout) parentLayout).c0(eVar, false);
                    }
                }
                sqfVar.finishFragment();
                return;
            default:
                d21Var.c(false);
                jr5 parentLayout2 = sqfVar.getParentLayout();
                if (parentLayout2 != null) {
                    ArrayList arrayList2 = new ArrayList(parentLayout2.getFragmentStack());
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj3 = arrayList2.get(i2);
                        i2++;
                        e eVar2 = (e) obj3;
                        if ((eVar2 instanceof wrf) || (eVar2 instanceof zqf) || (eVar2 instanceof jsf)) {
                            ((ActionBarLayout) parentLayout2).c0(eVar2, false);
                        }
                    }
                }
                if (str != null) {
                    u41.b0(sqfVar).f0(str, false);
                    return;
                }
                n41 I = u41.b0(sqfVar).I(2131623990, ki6.M0(2131742635, null), ki6.M0(2131742633, null));
                I.j = 5000;
                I.j();
                return;
        }
    }
}
