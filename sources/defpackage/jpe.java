package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
public abstract class jpe {
    public static void a(ArrayList arrayList) {
        boolean z;
        HashMap hashMap = new HashMap(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            es2 es2Var = (es2) obj;
            y73 y73Var = new y73(es2Var);
            for (i89 i89Var : es2Var.b) {
                boolean z2 = es2Var.e;
                z73 z73Var = new z73(i89Var, z2);
                if (!hashMap.containsKey(z73Var)) {
                    hashMap.put(z73Var, new HashSet());
                }
                Set set = (Set) hashMap.get(z73Var);
                if (!set.isEmpty() && !z2) {
                    throw new IllegalArgumentException("Multiple components provide " + i89Var + ".");
                }
                set.add(y73Var);
            }
        }
        for (Set<y73> set2 : hashMap.values()) {
            for (y73 y73Var2 : set2) {
                for (zg3 zg3Var : y73Var2.a.c) {
                    if (zg3Var.c == 0) {
                        i89 i89Var2 = zg3Var.a;
                        if (zg3Var.b == 2) {
                            z = true;
                        } else {
                            z = false;
                        }
                        Set<y73> set3 = (Set) hashMap.get(new z73(i89Var2, z));
                        if (set3 != null) {
                            for (y73 y73Var3 : set3) {
                                y73Var2.b.add(y73Var3);
                                y73Var3.c.add(y73Var2);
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
            y73 y73Var4 = (y73) it.next();
            if (y73Var4.c.isEmpty()) {
                hashSet2.add(y73Var4);
            }
        }
        while (!hashSet2.isEmpty()) {
            y73 y73Var5 = (y73) hashSet2.iterator().next();
            hashSet2.remove(y73Var5);
            i++;
            Iterator it2 = y73Var5.b.iterator();
            while (it2.hasNext()) {
                y73 y73Var6 = (y73) it2.next();
                y73Var6.c.remove(y73Var5);
                if (y73Var6.c.isEmpty()) {
                    hashSet2.add(y73Var6);
                }
            }
        }
        if (i == arrayList.size()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it3 = hashSet.iterator();
        while (it3.hasNext()) {
            y73 y73Var7 = (y73) it3.next();
            if (!y73Var7.c.isEmpty() && !y73Var7.b.isEmpty()) {
                arrayList2.add(y73Var7.a);
            }
        }
        throw new RuntimeException("Dependency cycle detected: " + Arrays.toString(arrayList2.toArray()));
    }
}
