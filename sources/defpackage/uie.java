package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
public abstract class uie {
    public static void a(ArrayList arrayList) {
        boolean z;
        HashMap hashMap = new HashMap(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            oq2 oq2Var = (oq2) obj;
            a63 a63Var = new a63(oq2Var);
            for (q29 q29Var : oq2Var.b) {
                boolean z2 = oq2Var.e;
                b63 b63Var = new b63(q29Var, z2);
                if (!hashMap.containsKey(b63Var)) {
                    hashMap.put(b63Var, new HashSet());
                }
                Set set = (Set) hashMap.get(b63Var);
                if (!set.isEmpty() && !z2) {
                    throw new IllegalArgumentException("Multiple components provide " + q29Var + ".");
                }
                set.add(a63Var);
            }
        }
        for (Set<a63> set2 : hashMap.values()) {
            for (a63 a63Var2 : set2) {
                for (ze3 ze3Var : a63Var2.a.c) {
                    if (ze3Var.c == 0) {
                        q29 q29Var2 = ze3Var.a;
                        if (ze3Var.b == 2) {
                            z = true;
                        } else {
                            z = false;
                        }
                        Set<a63> set3 = (Set) hashMap.get(new b63(q29Var2, z));
                        if (set3 != null) {
                            for (a63 a63Var3 : set3) {
                                a63Var2.b.add(a63Var3);
                                a63Var3.c.add(a63Var2);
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
            a63 a63Var4 = (a63) it.next();
            if (a63Var4.c.isEmpty()) {
                hashSet2.add(a63Var4);
            }
        }
        while (!hashSet2.isEmpty()) {
            a63 a63Var5 = (a63) hashSet2.iterator().next();
            hashSet2.remove(a63Var5);
            i++;
            Iterator it2 = a63Var5.b.iterator();
            while (it2.hasNext()) {
                a63 a63Var6 = (a63) it2.next();
                a63Var6.c.remove(a63Var5);
                if (a63Var6.c.isEmpty()) {
                    hashSet2.add(a63Var6);
                }
            }
        }
        if (i == arrayList.size()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it3 = hashSet.iterator();
        while (it3.hasNext()) {
            a63 a63Var7 = (a63) it3.next();
            if (!a63Var7.c.isEmpty() && !a63Var7.b.isEmpty()) {
                arrayList2.add(a63Var7.a);
            }
        }
        throw new RuntimeException("Dependency cycle detected: " + Arrays.toString(arrayList2.toArray()));
    }
}
