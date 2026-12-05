package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
public final class kt4 implements it4 {
    public final lt4 a;

    public kt4(lt4 lt4Var) {
        this.a = lt4Var;
    }

    @Override
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        boolean U;
        lt4 lt4Var = this.a;
        ArrayList arrayList3 = lt4Var.n;
        if (lt4.K(2)) {
            Log.v("FragmentManager", "FragmentManager has the following pending actions inside of prepareBackStackState: " + lt4Var.a);
        }
        if (lt4Var.d.isEmpty()) {
            Log.i("FragmentManager", "Ignoring call to start back stack pop because the back stack is empty.");
            U = false;
        } else {
            ie0 ie0Var = (ie0) a10.g(1, lt4Var.d);
            lt4Var.h = ie0Var;
            ArrayList arrayList4 = ie0Var.a;
            int size = arrayList4.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList4.get(i);
                i++;
                is4 is4Var = ((bu4) obj).b;
                if (is4Var != null) {
                    is4Var.y = true;
                }
            }
            U = lt4Var.U(arrayList, arrayList2, -1, 0);
        }
        if (!arrayList3.isEmpty() && arrayList.size() > 0) {
            ((Boolean) arrayList2.get(arrayList.size() - 1)).getClass();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int size2 = arrayList.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList.get(i2);
                i2++;
                linkedHashSet.addAll(lt4.F((ie0) obj2));
            }
            int size3 = arrayList3.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList3.get(i3);
                i3++;
                if (obj3 == null) {
                    Iterator it = linkedHashSet.iterator();
                    if (it.hasNext()) {
                        is4 is4Var2 = (is4) it.next();
                        throw null;
                    }
                } else {
                    ucc.d();
                    return false;
                }
            }
        }
        return U;
    }
}
