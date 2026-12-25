package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
public final class ez4 implements cz4 {
    public final fz4 a;

    public ez4(fz4 fz4Var) {
        this.a = fz4Var;
    }

    @Override
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        boolean U;
        fz4 fz4Var = this.a;
        ArrayList arrayList3 = fz4Var.n;
        if (fz4.K(2)) {
            Log.v("FragmentManager", "FragmentManager has the following pending actions inside of prepareBackStackState: " + fz4Var.a);
        }
        if (fz4Var.d.isEmpty()) {
            Log.i("FragmentManager", "Ignoring call to start back stack pop because the back stack is empty.");
            U = false;
        } else {
            eg0 eg0Var = (eg0) y50.g(1, fz4Var.d);
            fz4Var.h = eg0Var;
            ArrayList arrayList4 = eg0Var.a;
            int size = arrayList4.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList4.get(i);
                i++;
                cy4 cy4Var = ((vz4) obj).b;
                if (cy4Var != null) {
                    cy4Var.y = true;
                }
            }
            U = fz4Var.U(arrayList, arrayList2, -1, 0);
        }
        if (!arrayList3.isEmpty() && arrayList.size() > 0) {
            ((Boolean) arrayList2.get(arrayList.size() - 1)).getClass();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int size2 = arrayList.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList.get(i2);
                i2++;
                linkedHashSet.addAll(fz4.F((eg0) obj2));
            }
            int size3 = arrayList3.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList3.get(i3);
                i3++;
                if (obj3 == null) {
                    Iterator it = linkedHashSet.iterator();
                    if (it.hasNext()) {
                        cy4 cy4Var2 = (cy4) it.next();
                        throw null;
                    }
                } else {
                    qac.n();
                    return false;
                }
            }
        }
        return U;
    }
}
