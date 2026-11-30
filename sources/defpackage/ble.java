package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
public abstract class ble {
    public static void a(ArrayList arrayList) {
        boolean z;
        HashMap hashMap = new HashMap(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            pq2 pq2Var = (pq2) obj;
            c63 c63Var = new c63(pq2Var);
            for (y39 y39Var : pq2Var.b) {
                boolean z2 = pq2Var.e;
                d63 d63Var = new d63(y39Var, z2);
                if (!hashMap.containsKey(d63Var)) {
                    hashMap.put(d63Var, new HashSet());
                }
                Set set = (Set) hashMap.get(d63Var);
                if (!set.isEmpty() && !z2) {
                    throw new IllegalArgumentException("Multiple components provide " + y39Var + ".");
                }
                set.add(c63Var);
            }
        }
        for (Set<c63> set2 : hashMap.values()) {
            for (c63 c63Var2 : set2) {
                for (cf3 cf3Var : c63Var2.a.c) {
                    if (cf3Var.c == 0) {
                        y39 y39Var2 = cf3Var.a;
                        if (cf3Var.b == 2) {
                            z = true;
                        } else {
                            z = false;
                        }
                        Set<c63> set3 = (Set) hashMap.get(new d63(y39Var2, z));
                        if (set3 != null) {
                            for (c63 c63Var3 : set3) {
                                c63Var2.b.add(c63Var3);
                                c63Var3.c.add(c63Var2);
                            }
                        }
                    }
                }
            }
        }
        HashSet hashSet = new HashSet();
        for (Set set4 : hashMap.values()) {
            hashSet.addAll(set4);
        }
        HashSet hashSet2 = new HashSet();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            c63 c63Var4 = (c63) it.next();
            if (c63Var4.c.isEmpty()) {
                hashSet2.add(c63Var4);
            }
        }
        while (!hashSet2.isEmpty()) {
            c63 c63Var5 = (c63) hashSet2.iterator().next();
            hashSet2.remove(c63Var5);
            i++;
            Iterator it2 = c63Var5.b.iterator();
            while (it2.hasNext()) {
                c63 c63Var6 = (c63) it2.next();
                c63Var6.c.remove(c63Var5);
                if (c63Var6.c.isEmpty()) {
                    hashSet2.add(c63Var6);
                }
            }
        }
        if (i == arrayList.size()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it3 = hashSet.iterator();
        while (it3.hasNext()) {
            c63 c63Var7 = (c63) it3.next();
            if (!c63Var7.c.isEmpty() && !c63Var7.b.isEmpty()) {
                arrayList2.add(c63Var7.a);
            }
        }
        throw new RuntimeException("Dependency cycle detected: " + Arrays.toString(arrayList2.toArray()));
    }
}
