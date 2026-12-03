package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
public final class at4 implements ys4 {
    public final bt4 a;

    public at4(bt4 bt4Var) {
        this.a = bt4Var;
    }

    @Override
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        boolean U;
        bt4 bt4Var = this.a;
        ArrayList arrayList3 = bt4Var.n;
        if (bt4.K(2)) {
            Log.v("FragmentManager", "FragmentManager has the following pending actions inside of prepareBackStackState: " + bt4Var.a);
        }
        if (bt4Var.d.isEmpty()) {
            Log.i("FragmentManager", "Ignoring call to start back stack pop because the back stack is empty.");
            U = false;
        } else {
            he0 he0Var = (he0) z00.g(1, bt4Var.d);
            bt4Var.h = he0Var;
            ArrayList arrayList4 = he0Var.a;
            int size = arrayList4.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList4.get(i);
                i++;
                yr4 yr4Var = ((rt4) obj).b;
                if (yr4Var != null) {
                    yr4Var.y = true;
                }
            }
            U = bt4Var.U(arrayList, arrayList2, -1, 0);
        }
        if (!arrayList3.isEmpty() && arrayList.size() > 0) {
            ((Boolean) arrayList2.get(arrayList.size() - 1)).getClass();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int size2 = arrayList.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList.get(i2);
                i2++;
                linkedHashSet.addAll(bt4.F((he0) obj2));
            }
            int size3 = arrayList3.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList3.get(i3);
                i3++;
                if (obj3 == null) {
                    Iterator it = linkedHashSet.iterator();
                    if (it.hasNext()) {
                        yr4 yr4Var2 = (yr4) it.next();
                        throw null;
                    }
                } else {
                    qkc.c();
                    return false;
                }
            }
        }
        return U;
    }
}
