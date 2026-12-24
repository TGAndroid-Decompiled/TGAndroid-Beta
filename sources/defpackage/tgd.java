package defpackage;

import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
public final class tgd implements kyc {
    public final byte a;
    public final wgd b;
    public final l31 c;

    public tgd(wgd wgdVar, l31 l31Var, byte b) {
        this.a = b;
        this.b = wgdVar;
        this.c = l31Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        l31 l31Var = this.c;
        wgd wgdVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                l31Var.c(false);
                if (str != null) {
                    d61.b0(wgdVar).f0(str, false);
                    return;
                }
                hx5 parentLayout = wgdVar.getParentLayout();
                if (parentLayout == null) {
                    wgdVar.finishFragment();
                    return;
                }
                ArrayList arrayList = new ArrayList(parentLayout.getFragmentStack());
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    e eVar = (e) obj2;
                    if ((eVar instanceof cid) || (eVar instanceof ehd) || (eVar instanceof pid) || (eVar instanceof wgd)) {
                        ((ActionBarLayout) parentLayout).c0(eVar, false);
                    }
                }
                wgdVar.finishFragment();
                return;
            default:
                l31Var.c(false);
                hx5 parentLayout2 = wgdVar.getParentLayout();
                if (parentLayout2 != null) {
                    ArrayList arrayList2 = new ArrayList(parentLayout2.getFragmentStack());
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj3 = arrayList2.get(i2);
                        i2++;
                        e eVar2 = (e) obj3;
                        if ((eVar2 instanceof cid) || (eVar2 instanceof ehd) || (eVar2 instanceof pid)) {
                            ((ActionBarLayout) parentLayout2).c0(eVar2, false);
                        }
                    }
                }
                if (str != null) {
                    d61.b0(wgdVar).f0(str, false);
                    return;
                }
                w51 I = d61.b0(wgdVar).I(2131623990, xo6.M0(2131742632, null), xo6.M0(2131742630, null));
                I.j = 5000;
                I.j();
                return;
        }
    }
}
