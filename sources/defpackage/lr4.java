package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
public final class lr4 implements jr4 {
    public final mr4 a;

    public lr4(mr4 mr4Var) {
        this.a = mr4Var;
    }

    @Override
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        boolean U;
        mr4 mr4Var = this.a;
        ArrayList arrayList3 = mr4Var.n;
        if (mr4.K(2)) {
            Log.v("FragmentManager", "FragmentManager has the following pending actions inside of prepareBackStackState: " + mr4Var.a);
        }
        if (mr4Var.d.isEmpty()) {
            Log.i("FragmentManager", "Ignoring call to start back stack pop because the back stack is empty.");
            U = false;
        } else {
            kd0 kd0Var = (kd0) b00.g(1, mr4Var.d);
            mr4Var.h = kd0Var;
            ArrayList arrayList4 = kd0Var.a;
            int size = arrayList4.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList4.get(i);
                i++;
                jq4 jq4Var = ((cs4) obj).b;
                if (jq4Var != null) {
                    jq4Var.y = true;
                }
            }
            U = mr4Var.U(arrayList, arrayList2, -1, 0);
        }
        if (!arrayList3.isEmpty() && arrayList.size() > 0) {
            ((Boolean) arrayList2.get(arrayList.size() - 1)).getClass();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int size2 = arrayList.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList.get(i2);
                i2++;
                linkedHashSet.addAll(mr4.F((kd0) obj2));
            }
            int size3 = arrayList3.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList3.get(i3);
                i3++;
                if (obj3 == null) {
                    Iterator it = linkedHashSet.iterator();
                    if (it.hasNext()) {
                        jq4 jq4Var2 = (jq4) it.next();
                        throw null;
                    }
                } else {
                    fhc.d();
                    return false;
                }
            }
        }
        return U;
    }
}
