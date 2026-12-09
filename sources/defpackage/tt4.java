package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
public final class tt4 implements rt4 {
    public final ut4 a;

    public tt4(ut4 ut4Var) {
        this.a = ut4Var;
    }

    @Override
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        boolean U;
        ut4 ut4Var = this.a;
        ArrayList arrayList3 = ut4Var.n;
        if (ut4.K(2)) {
            Log.v("FragmentManager", "FragmentManager has the following pending actions inside of prepareBackStackState: " + ut4Var.a);
        }
        if (ut4Var.d.isEmpty()) {
            Log.i("FragmentManager", "Ignoring call to start back stack pop because the back stack is empty.");
            U = false;
        } else {
            se0 se0Var = (se0) k10.g(1, ut4Var.d);
            ut4Var.h = se0Var;
            ArrayList arrayList4 = se0Var.a;
            int size = arrayList4.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList4.get(i);
                i++;
                qs4 qs4Var = ((ku4) obj).b;
                if (qs4Var != null) {
                    qs4Var.y = true;
                }
            }
            U = ut4Var.U(arrayList, arrayList2, -1, 0);
        }
        if (!arrayList3.isEmpty() && arrayList.size() > 0) {
            ((Boolean) arrayList2.get(arrayList.size() - 1)).getClass();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int size2 = arrayList.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList.get(i2);
                i2++;
                linkedHashSet.addAll(ut4.F((se0) obj2));
            }
            int size3 = arrayList3.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList3.get(i3);
                i3++;
                if (obj3 == null) {
                    Iterator it = linkedHashSet.iterator();
                    if (it.hasNext()) {
                        qs4 qs4Var2 = (qs4) it.next();
                        throw null;
                    }
                } else {
                    ffc.d();
                    return false;
                }
            }
        }
        return U;
    }
}
