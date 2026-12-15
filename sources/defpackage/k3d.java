package defpackage;

import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
public final class k3d implements qmc {
    public final byte a;
    public final n3d b;
    public final u11 c;

    public k3d(n3d n3dVar, u11 u11Var, byte b) {
        this.a = b;
        this.b = n3dVar;
        this.c = u11Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        u11 u11Var = this.c;
        n3d n3dVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                u11Var.c(false);
                if (str != null) {
                    m41.b0(n3dVar).f0(str, false);
                    return;
                }
                dr5 parentLayout = n3dVar.getParentLayout();
                if (parentLayout == null) {
                    n3dVar.finishFragment();
                    return;
                }
                ArrayList arrayList = new ArrayList(parentLayout.getFragmentStack());
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    e eVar = (e) obj2;
                    if ((eVar instanceof r4d) || (eVar instanceof u3d) || (eVar instanceof f5d) || (eVar instanceof n3d)) {
                        ((ActionBarLayout) parentLayout).b0(eVar, false);
                    }
                }
                n3dVar.finishFragment();
                return;
            default:
                u11Var.c(false);
                dr5 parentLayout2 = n3dVar.getParentLayout();
                if (parentLayout2 != null) {
                    ArrayList arrayList2 = new ArrayList(parentLayout2.getFragmentStack());
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj3 = arrayList2.get(i2);
                        i2++;
                        e eVar2 = (e) obj3;
                        if ((eVar2 instanceof r4d) || (eVar2 instanceof u3d) || (eVar2 instanceof f5d)) {
                            ((ActionBarLayout) parentLayout2).b0(eVar2, false);
                        }
                    }
                }
                if (str != null) {
                    m41.b0(n3dVar).f0(str, false);
                    return;
                }
                e41 I = m41.b0(n3dVar).I(2131623990, fi6.M0(2131742744, null), fi6.M0(2131742742, null));
                I.j = 5000;
                I.j();
                return;
        }
    }
}
