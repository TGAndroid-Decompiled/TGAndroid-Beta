package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
public final class az4 implements yy4 {
    public final bz4 a;

    public az4(bz4 bz4Var) {
        this.a = bz4Var;
    }

    @Override
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        boolean U;
        bz4 bz4Var = this.a;
        ArrayList arrayList3 = bz4Var.n;
        if (bz4.K(2)) {
            Log.v("FragmentManager", "FragmentManager has the following pending actions inside of prepareBackStackState: " + bz4Var.a);
        }
        if (bz4Var.d.isEmpty()) {
            Log.i("FragmentManager", "Ignoring call to start back stack pop because the back stack is empty.");
            U = false;
        } else {
            cg0 cg0Var = (cg0) w50.g(1, bz4Var.d);
            bz4Var.h = cg0Var;
            ArrayList arrayList4 = cg0Var.a;
            int size = arrayList4.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList4.get(i);
                i++;
                yx4 yx4Var = ((rz4) obj).b;
                if (yx4Var != null) {
                    yx4Var.y = true;
                }
            }
            U = bz4Var.U(arrayList, arrayList2, -1, 0);
        }
        if (!arrayList3.isEmpty() && arrayList.size() > 0) {
            ((Boolean) arrayList2.get(arrayList.size() - 1)).getClass();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int size2 = arrayList.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList.get(i2);
                i2++;
                linkedHashSet.addAll(bz4.F((cg0) obj2));
            }
            int size3 = arrayList3.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList3.get(i3);
                i3++;
                if (obj3 == null) {
                    Iterator it = linkedHashSet.iterator();
                    if (it.hasNext()) {
                        yx4 yx4Var2 = (yx4) it.next();
                        throw null;
                    }
                } else {
                    zwd.f();
                    return false;
                }
            }
        }
        return U;
    }
}
