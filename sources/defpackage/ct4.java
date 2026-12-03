package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
public final class ct4 implements at4 {
    public final dt4 a;

    public ct4(dt4 dt4Var) {
        this.a = dt4Var;
    }

    @Override
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        boolean U;
        dt4 dt4Var = this.a;
        ArrayList arrayList3 = dt4Var.n;
        if (dt4.K(2)) {
            Log.v("FragmentManager", "FragmentManager has the following pending actions inside of prepareBackStackState: " + dt4Var.a);
        }
        if (dt4Var.d.isEmpty()) {
            Log.i("FragmentManager", "Ignoring call to start back stack pop because the back stack is empty.");
            U = false;
        } else {
            ie0 ie0Var = (ie0) a10.g(1, dt4Var.d);
            dt4Var.h = ie0Var;
            ArrayList arrayList4 = ie0Var.a;
            int size = arrayList4.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList4.get(i);
                i++;
                as4 as4Var = ((tt4) obj).b;
                if (as4Var != null) {
                    as4Var.y = true;
                }
            }
            U = dt4Var.U(arrayList, arrayList2, -1, 0);
        }
        if (!arrayList3.isEmpty() && arrayList.size() > 0) {
            ((Boolean) arrayList2.get(arrayList.size() - 1)).getClass();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int size2 = arrayList.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList.get(i2);
                i2++;
                linkedHashSet.addAll(dt4.F((ie0) obj2));
            }
            int size3 = arrayList3.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList3.get(i3);
                i3++;
                if (obj3 == null) {
                    Iterator it = linkedHashSet.iterator();
                    if (it.hasNext()) {
                        as4 as4Var2 = (as4) it.next();
                        throw null;
                    }
                } else {
                    rkc.c();
                    return false;
                }
            }
        }
        return U;
    }
}
