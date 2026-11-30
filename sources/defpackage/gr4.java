package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
public final class gr4 implements er4 {
    public final hr4 a;

    public gr4(hr4 hr4Var) {
        this.a = hr4Var;
    }

    @Override
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        boolean U;
        hr4 hr4Var = this.a;
        ArrayList arrayList3 = hr4Var.n;
        if (hr4.K(2)) {
            Log.v("FragmentManager", "FragmentManager has the following pending actions inside of prepareBackStackState: " + hr4Var.a);
        }
        if (hr4Var.d.isEmpty()) {
            Log.i("FragmentManager", "Ignoring call to start back stack pop because the back stack is empty.");
            U = false;
        } else {
            kd0 kd0Var = (kd0) b00.g(1, hr4Var.d);
            hr4Var.h = kd0Var;
            ArrayList arrayList4 = kd0Var.a;
            int size = arrayList4.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList4.get(i);
                i++;
                eq4 eq4Var = ((xr4) obj).b;
                if (eq4Var != null) {
                    eq4Var.y = true;
                }
            }
            U = hr4Var.U(arrayList, arrayList2, -1, 0);
        }
        if (!arrayList3.isEmpty() && arrayList.size() > 0) {
            ((Boolean) arrayList2.get(arrayList.size() - 1)).getClass();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int size2 = arrayList.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList.get(i2);
                i2++;
                linkedHashSet.addAll(hr4.F((kd0) obj2));
            }
            int size3 = arrayList3.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList3.get(i3);
                i3++;
                if (obj3 == null) {
                    Iterator it = linkedHashSet.iterator();
                    if (it.hasNext()) {
                        eq4 eq4Var2 = (eq4) it.next();
                        throw null;
                    }
                } else {
                    wtb.o();
                    return false;
                }
            }
        }
        return U;
    }
}
