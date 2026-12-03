package defpackage;

import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
public final class jzc implements pic {
    public final byte a;
    public final mzc b;
    public final j11 c;

    public jzc(mzc mzcVar, j11 j11Var, byte b) {
        this.a = b;
        this.b = mzcVar;
        this.c = j11Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        j11 j11Var = this.c;
        mzc mzcVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                j11Var.c(false);
                if (str != null) {
                    b41.b0(mzcVar).f0(str, false);
                    return;
                }
                qo5 parentLayout = mzcVar.getParentLayout();
                if (parentLayout == null) {
                    mzcVar.finishFragment();
                    return;
                }
                ArrayList arrayList = new ArrayList(parentLayout.getFragmentStack());
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    e eVar = (e) obj2;
                    if ((eVar instanceof r0d) || (eVar instanceof uzc) || (eVar instanceof e1d) || (eVar instanceof mzc)) {
                        ((ActionBarLayout) parentLayout).c0(eVar, false);
                    }
                }
                mzcVar.finishFragment();
                return;
            default:
                j11Var.c(false);
                qo5 parentLayout2 = mzcVar.getParentLayout();
                if (parentLayout2 != null) {
                    ArrayList arrayList2 = new ArrayList(parentLayout2.getFragmentStack());
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj3 = arrayList2.get(i2);
                        i2++;
                        e eVar2 = (e) obj3;
                        if ((eVar2 instanceof r0d) || (eVar2 instanceof uzc) || (eVar2 instanceof e1d)) {
                            ((ActionBarLayout) parentLayout2).c0(eVar2, false);
                        }
                    }
                }
                if (str != null) {
                    b41.b0(mzcVar).f0(str, false);
                    return;
                }
                t31 I = b41.b0(mzcVar).I(2131623990, of6.M0(2131742828, null), of6.M0(2131742826, null));
                I.j = 5000;
                I.j();
                return;
        }
    }
}
