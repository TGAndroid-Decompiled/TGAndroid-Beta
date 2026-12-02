package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
public final class bt4 implements zs4 {
    public final ct4 a;

    public bt4(ct4 ct4Var) {
        this.a = ct4Var;
    }

    @Override
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        boolean U;
        ct4 ct4Var = this.a;
        ArrayList arrayList3 = ct4Var.n;
        if (ct4.K(2)) {
            Log.v("FragmentManager", "FragmentManager has the following pending actions inside of prepareBackStackState: " + ct4Var.a);
        }
        if (ct4Var.d.isEmpty()) {
            Log.i("FragmentManager", "Ignoring call to start back stack pop because the back stack is empty.");
            U = false;
        } else {
            he0 he0Var = (he0) z00.g(1, ct4Var.d);
            ct4Var.h = he0Var;
            ArrayList arrayList4 = he0Var.a;
            int size = arrayList4.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList4.get(i);
                i++;
                zr4 zr4Var = ((st4) obj).b;
                if (zr4Var != null) {
                    zr4Var.y = true;
                }
            }
            U = ct4Var.U(arrayList, arrayList2, -1, 0);
        }
        if (!arrayList3.isEmpty() && arrayList.size() > 0) {
            ((Boolean) arrayList2.get(arrayList.size() - 1)).getClass();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int size2 = arrayList.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList.get(i2);
                i2++;
                linkedHashSet.addAll(ct4.F((he0) obj2));
            }
            int size3 = arrayList3.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList3.get(i3);
                i3++;
                if (obj3 == null) {
                    Iterator it = linkedHashSet.iterator();
                    if (it.hasNext()) {
                        zr4 zr4Var2 = (zr4) it.next();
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
