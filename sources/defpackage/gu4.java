package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
public final class gu4 implements eu4 {
    public final hu4 a;

    public gu4(hu4 hu4Var) {
        this.a = hu4Var;
    }

    @Override
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        boolean U;
        hu4 hu4Var = this.a;
        ArrayList arrayList3 = hu4Var.n;
        if (hu4.K(2)) {
            Log.v("FragmentManager", "FragmentManager has the following pending actions inside of prepareBackStackState: " + hu4Var.a);
        }
        if (hu4Var.d.isEmpty()) {
            Log.i("FragmentManager", "Ignoring call to start back stack pop because the back stack is empty.");
            U = false;
        } else {
            te0 te0Var = (te0) o40.h(1, hu4Var.d);
            hu4Var.h = te0Var;
            ArrayList arrayList4 = te0Var.a;
            int size = arrayList4.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList4.get(i);
                i++;
                et4 et4Var = ((xu4) obj).b;
                if (et4Var != null) {
                    et4Var.y = true;
                }
            }
            U = hu4Var.U(arrayList, arrayList2, -1, 0);
        }
        if (!arrayList3.isEmpty() && arrayList.size() > 0) {
            ((Boolean) arrayList2.get(arrayList.size() - 1)).getClass();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int size2 = arrayList.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList.get(i2);
                i2++;
                linkedHashSet.addAll(hu4.F((te0) obj2));
            }
            int size3 = arrayList3.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList3.get(i3);
                i3++;
                if (obj3 == null) {
                    Iterator it = linkedHashSet.iterator();
                    if (it.hasNext()) {
                        et4 et4Var2 = (et4) it.next();
                        throw null;
                    }
                } else {
                    gic.e();
                    return false;
                }
            }
        }
        return U;
    }
}
