package defpackage;

import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
public final class q1d implements xkc {
    public final byte a;
    public final t1d b;
    public final u11 c;

    public q1d(t1d t1dVar, u11 u11Var, byte b) {
        this.a = b;
        this.b = t1dVar;
        this.c = u11Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        u11 u11Var = this.c;
        t1d t1dVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                u11Var.c(false);
                if (str != null) {
                    m41.b0(t1dVar).f0(str, false);
                    return;
                }
                iq5 parentLayout = t1dVar.getParentLayout();
                if (parentLayout == null) {
                    t1dVar.finishFragment();
                    return;
                }
                ArrayList arrayList = new ArrayList(parentLayout.getFragmentStack());
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    e eVar = (e) obj2;
                    if ((eVar instanceof x2d) || (eVar instanceof a2d) || (eVar instanceof m3d) || (eVar instanceof t1d)) {
                        ((ActionBarLayout) parentLayout).b0(eVar, false);
                    }
                }
                t1dVar.finishFragment();
                return;
            default:
                u11Var.c(false);
                iq5 parentLayout2 = t1dVar.getParentLayout();
                if (parentLayout2 != null) {
                    ArrayList arrayList2 = new ArrayList(parentLayout2.getFragmentStack());
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj3 = arrayList2.get(i2);
                        i2++;
                        e eVar2 = (e) obj3;
                        if ((eVar2 instanceof x2d) || (eVar2 instanceof a2d) || (eVar2 instanceof m3d)) {
                            ((ActionBarLayout) parentLayout2).b0(eVar2, false);
                        }
                    }
                }
                if (str != null) {
                    m41.b0(t1dVar).f0(str, false);
                    return;
                }
                e41 I = m41.b0(t1dVar).I(2131623990, jh6.M0(2131742761, null), jh6.M0(2131742759, null));
                I.j = 5000;
                I.j();
                return;
        }
    }
}
