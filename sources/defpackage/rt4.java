package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
public final class rt4 implements pt4 {
    public final st4 a;

    public rt4(st4 st4Var) {
        this.a = st4Var;
    }

    @Override
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        boolean U;
        st4 st4Var = this.a;
        ArrayList arrayList3 = st4Var.n;
        if (st4.K(2)) {
            Log.v("FragmentManager", "FragmentManager has the following pending actions inside of prepareBackStackState: " + st4Var.a);
        }
        if (st4Var.d.isEmpty()) {
            Log.i("FragmentManager", "Ignoring call to start back stack pop because the back stack is empty.");
            U = false;
        } else {
            se0 se0Var = (se0) j10.g(1, st4Var.d);
            st4Var.h = se0Var;
            ArrayList arrayList4 = se0Var.a;
            int size = arrayList4.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList4.get(i);
                i++;
                os4 os4Var = ((iu4) obj).b;
                if (os4Var != null) {
                    os4Var.y = true;
                }
            }
            U = st4Var.U(arrayList, arrayList2, -1, 0);
        }
        if (!arrayList3.isEmpty() && arrayList.size() > 0) {
            ((Boolean) arrayList2.get(arrayList.size() - 1)).getClass();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int size2 = arrayList.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList.get(i2);
                i2++;
                linkedHashSet.addAll(st4.F((se0) obj2));
            }
            int size3 = arrayList3.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList3.get(i3);
                i3++;
                if (obj3 == null) {
                    Iterator it = linkedHashSet.iterator();
                    if (it.hasNext()) {
                        os4 os4Var2 = (os4) it.next();
                        throw null;
                    }
                } else {
                    odc.d();
                    return false;
                }
            }
        }
        return U;
    }
}
