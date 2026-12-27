package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
public abstract class gpg {
    public static void a(ArrayList arrayList) {
        boolean z;
        HashMap hashMap = new HashMap(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            qu2 qu2Var = (qu2) obj;
            na3 na3Var = new na3(qu2Var);
            for (yh9 yh9Var : qu2Var.b) {
                boolean z2 = qu2Var.e;
                oa3 oa3Var = new oa3(yh9Var, z2);
                if (!hashMap.containsKey(oa3Var)) {
                    hashMap.put(oa3Var, new HashSet());
                }
                Set set = (Set) hashMap.get(oa3Var);
                if (!set.isEmpty() && !z2) {
                    throw new IllegalArgumentException("Multiple components provide " + yh9Var + ".");
                }
                set.add(na3Var);
            }
        }
        for (Set<na3> set2 : hashMap.values()) {
            for (na3 na3Var2 : set2) {
                for (xk3 xk3Var : na3Var2.a.c) {
                    if (xk3Var.c == 0) {
                        yh9 yh9Var2 = xk3Var.a;
                        if (xk3Var.b == 2) {
                            z = true;
                        } else {
                            z = false;
                        }
                        Set<na3> set3 = (Set) hashMap.get(new oa3(yh9Var2, z));
                        if (set3 != null) {
                            for (na3 na3Var3 : set3) {
                                na3Var2.b.add(na3Var3);
                                na3Var3.c.add(na3Var2);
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
            na3 na3Var4 = (na3) it.next();
            if (na3Var4.c.isEmpty()) {
                hashSet2.add(na3Var4);
            }
        }
        while (!hashSet2.isEmpty()) {
            na3 na3Var5 = (na3) hashSet2.iterator().next();
            hashSet2.remove(na3Var5);
            i++;
            Iterator it2 = na3Var5.b.iterator();
            while (it2.hasNext()) {
                na3 na3Var6 = (na3) it2.next();
                na3Var6.c.remove(na3Var5);
                if (na3Var6.c.isEmpty()) {
                    hashSet2.add(na3Var6);
                }
            }
        }
        if (i == arrayList.size()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it3 = hashSet.iterator();
        while (it3.hasNext()) {
            na3 na3Var7 = (na3) it3.next();
            if (!na3Var7.c.isEmpty() && !na3Var7.b.isEmpty()) {
                arrayList2.add(na3Var7.a);
            }
        }
        throw new RuntimeException("Dependency cycle detected: " + Arrays.toString(arrayList2.toArray()));
    }
}
