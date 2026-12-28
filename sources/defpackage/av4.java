package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
public final class av4 implements yu4 {
    public final bv4 a;

    public av4(bv4 bv4Var) {
        this.a = bv4Var;
    }

    @Override
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        boolean U;
        bv4 bv4Var = this.a;
        ArrayList arrayList3 = bv4Var.n;
        if (bv4.K(2)) {
            Log.v("FragmentManager", "FragmentManager has the following pending actions inside of prepareBackStackState: " + bv4Var.a);
        }
        if (bv4Var.d.isEmpty()) {
            Log.i("FragmentManager", "Ignoring call to start back stack pop because the back stack is empty.");
            U = false;
        } else {
            jf0 jf0Var = (jf0) h50.g(1, bv4Var.d);
            bv4Var.h = jf0Var;
            ArrayList arrayList4 = jf0Var.a;
            int size = arrayList4.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList4.get(i);
                i++;
                zt4 zt4Var = ((rv4) obj).b;
                if (zt4Var != null) {
                    zt4Var.y = true;
                }
            }
            U = bv4Var.U(arrayList, arrayList2, -1, 0);
        }
        if (!arrayList3.isEmpty() && arrayList.size() > 0) {
            ((Boolean) arrayList2.get(arrayList.size() - 1)).getClass();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int size2 = arrayList.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList.get(i2);
                i2++;
                linkedHashSet.addAll(bv4.F((jf0) obj2));
            }
            int size3 = arrayList3.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList3.get(i3);
                i3++;
                if (obj3 == null) {
                    Iterator it = linkedHashSet.iterator();
                    if (it.hasNext()) {
                        zt4 zt4Var2 = (zt4) it.next();
                        throw null;
                    }
                } else {
                    wte.g();
                    return false;
                }
            }
        }
        return U;
    }
}
