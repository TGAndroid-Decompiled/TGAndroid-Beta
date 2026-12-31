package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
public final class ns4 implements ls4 {
    public final os4 a;

    public ns4(os4 os4Var) {
        this.a = os4Var;
    }

    @Override
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        boolean U;
        os4 os4Var = this.a;
        ArrayList arrayList3 = os4Var.n;
        if (os4.K(2)) {
            Log.v("FragmentManager", "FragmentManager has the following pending actions inside of prepareBackStackState: " + os4Var.a);
        }
        if (os4Var.d.isEmpty()) {
            Log.i("FragmentManager", "Ignoring call to start back stack pop because the back stack is empty.");
            U = false;
        } else {
            df0 df0Var = (df0) c50.g(1, os4Var.d);
            os4Var.h = df0Var;
            ArrayList arrayList4 = df0Var.a;
            int size = arrayList4.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList4.get(i);
                i++;
                mr4 mr4Var = ((et4) obj).b;
                if (mr4Var != null) {
                    mr4Var.y = true;
                }
            }
            U = os4Var.U(arrayList, arrayList2, -1, 0);
        }
        if (!arrayList3.isEmpty() && arrayList.size() > 0) {
            ((Boolean) arrayList2.get(arrayList.size() - 1)).getClass();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int size2 = arrayList.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList.get(i2);
                i2++;
                linkedHashSet.addAll(os4.F((df0) obj2));
            }
            int size3 = arrayList3.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList3.get(i3);
                i3++;
                if (obj3 == null) {
                    Iterator it = linkedHashSet.iterator();
                    if (it.hasNext()) {
                        mr4 mr4Var2 = (mr4) it.next();
                        throw null;
                    }
                } else {
                    v8f.e();
                    return false;
                }
            }
        }
        return U;
    }
}
