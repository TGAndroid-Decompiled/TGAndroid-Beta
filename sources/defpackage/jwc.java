package defpackage;

import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
public final class jwc implements rfc {
    public final byte a;
    public final mwc b;
    public final l11 c;

    public jwc(mwc mwcVar, l11 l11Var, byte b) {
        this.a = b;
        this.b = mwcVar;
        this.c = l11Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        l11 l11Var = this.c;
        mwc mwcVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                l11Var.c(false);
                if (str != null) {
                    d41.b0(mwcVar).f0(str, false);
                    return;
                }
                qm5 parentLayout = mwcVar.getParentLayout();
                if (parentLayout == null) {
                    mwcVar.finishFragment();
                    return;
                }
                ArrayList arrayList = new ArrayList(parentLayout.getFragmentStack());
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    e eVar = (e) obj2;
                    if ((eVar instanceof rxc) || (eVar instanceof vwc) || (eVar instanceof yxc) || (eVar instanceof mwc)) {
                        ((ActionBarLayout) parentLayout).c0(eVar, false);
                    }
                }
                mwcVar.finishFragment();
                return;
            default:
                l11Var.c(false);
                qm5 parentLayout2 = mwcVar.getParentLayout();
                if (parentLayout2 != null) {
                    ArrayList arrayList2 = new ArrayList(parentLayout2.getFragmentStack());
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj3 = arrayList2.get(i2);
                        i2++;
                        e eVar2 = (e) obj3;
                        if ((eVar2 instanceof rxc) || (eVar2 instanceof vwc) || (eVar2 instanceof yxc)) {
                            ((ActionBarLayout) parentLayout2).c0(eVar2, false);
                        }
                    }
                }
                if (str != null) {
                    d41.b0(mwcVar).f0(str, false);
                    return;
                }
                v31 I = d41.b0(mwcVar).I(2131623990, nd6.M0(2131742810, null), nd6.M0(2131742808, null));
                I.j = 5000;
                I.j();
                return;
        }
    }
}
