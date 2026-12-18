package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
public final class cy4 implements ay4 {
    public final dy4 a;

    public cy4(dy4 dy4Var) {
        this.a = dy4Var;
    }

    @Override
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        boolean U;
        dy4 dy4Var = this.a;
        ArrayList arrayList3 = dy4Var.n;
        if (dy4.K(2)) {
            Log.v("FragmentManager", "FragmentManager has the following pending actions inside of prepareBackStackState: " + dy4Var.a);
        }
        if (dy4Var.d.isEmpty()) {
            Log.i("FragmentManager", "Ignoring call to start back stack pop because the back stack is empty.");
            U = false;
        } else {
            ef0 ef0Var = (ef0) y40.g(1, dy4Var.d);
            dy4Var.h = ef0Var;
            ArrayList arrayList4 = ef0Var.a;
            int size = arrayList4.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList4.get(i);
                i++;
                ax4 ax4Var = ((ty4) obj).b;
                if (ax4Var != null) {
                    ax4Var.y = true;
                }
            }
            U = dy4Var.U(arrayList, arrayList2, -1, 0);
        }
        if (!arrayList3.isEmpty() && arrayList.size() > 0) {
            ((Boolean) arrayList2.get(arrayList.size() - 1)).getClass();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int size2 = arrayList.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList.get(i2);
                i2++;
                linkedHashSet.addAll(dy4.F((ef0) obj2));
            }
            int size3 = arrayList3.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList3.get(i3);
                i3++;
                if (obj3 == null) {
                    Iterator it = linkedHashSet.iterator();
                    if (it.hasNext()) {
                        ax4 ax4Var2 = (ax4) it.next();
                        throw null;
                    }
                } else {
                    nhc.g();
                    return false;
                }
            }
        }
        return U;
    }
}
