package defpackage;

import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
public final class kxc implements ngc {
    public final byte a;
    public final nxc b;
    public final m01 c;

    public kxc(nxc nxcVar, m01 m01Var, byte b) {
        this.a = b;
        this.b = nxcVar;
        this.c = m01Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        m01 m01Var = this.c;
        nxc nxcVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                m01Var.c(false);
                if (str != null) {
                    e31.b0(nxcVar).f0(str, false);
                    return;
                }
                zm5 parentLayout = nxcVar.getParentLayout();
                if (parentLayout == null) {
                    nxcVar.finishFragment();
                    return;
                }
                ArrayList arrayList = new ArrayList(parentLayout.getFragmentStack());
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    e eVar = (e) obj2;
                    if ((eVar instanceof syc) || (eVar instanceof uxc) || (eVar instanceof gzc) || (eVar instanceof nxc)) {
                        ((ActionBarLayout) parentLayout).c0(eVar, false);
                    }
                }
                nxcVar.finishFragment();
                return;
            default:
                m01Var.c(false);
                zm5 parentLayout2 = nxcVar.getParentLayout();
                if (parentLayout2 != null) {
                    ArrayList arrayList2 = new ArrayList(parentLayout2.getFragmentStack());
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj3 = arrayList2.get(i2);
                        i2++;
                        e eVar2 = (e) obj3;
                        if ((eVar2 instanceof syc) || (eVar2 instanceof uxc) || (eVar2 instanceof gzc)) {
                            ((ActionBarLayout) parentLayout2).c0(eVar2, false);
                        }
                    }
                }
                if (str != null) {
                    e31.b0(nxcVar).f0(str, false);
                    return;
                }
                w21 I = e31.b0(nxcVar).I(2131623990, xd6.M0(2131742834, null), xd6.M0(2131742832, null));
                I.j = 5000;
                I.j();
                return;
        }
    }
}
