package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
public abstract class dne {
    public static void a(ArrayList arrayList) {
        boolean z;
        HashMap hashMap = new HashMap(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            wr2 wr2Var = (wr2) obj;
            r73 r73Var = new r73(wr2Var);
            for (t59 t59Var : wr2Var.b) {
                boolean z2 = wr2Var.e;
                s73 s73Var = new s73(t59Var, z2);
                if (!hashMap.containsKey(s73Var)) {
                    hashMap.put(s73Var, new HashSet());
                }
                Set set = (Set) hashMap.get(s73Var);
                if (!set.isEmpty() && !z2) {
                    throw new IllegalArgumentException("Multiple components provide " + t59Var + ".");
                }
                set.add(r73Var);
            }
        }
        for (Set<r73> set2 : hashMap.values()) {
            for (r73 r73Var2 : set2) {
                for (qg3 qg3Var : r73Var2.a.c) {
                    if (qg3Var.c == 0) {
                        t59 t59Var2 = qg3Var.a;
                        if (qg3Var.b == 2) {
                            z = true;
                        } else {
                            z = false;
                        }
                        Set<r73> set3 = (Set) hashMap.get(new s73(t59Var2, z));
                        if (set3 != null) {
                            for (r73 r73Var3 : set3) {
                                r73Var2.b.add(r73Var3);
                                r73Var3.c.add(r73Var2);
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
            r73 r73Var4 = (r73) it.next();
            if (r73Var4.c.isEmpty()) {
                hashSet2.add(r73Var4);
            }
        }
        while (!hashSet2.isEmpty()) {
            r73 r73Var5 = (r73) hashSet2.iterator().next();
            hashSet2.remove(r73Var5);
            i++;
            Iterator it2 = r73Var5.b.iterator();
            while (it2.hasNext()) {
                r73 r73Var6 = (r73) it2.next();
                r73Var6.c.remove(r73Var5);
                if (r73Var6.c.isEmpty()) {
                    hashSet2.add(r73Var6);
                }
            }
        }
        if (i == arrayList.size()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it3 = hashSet.iterator();
        while (it3.hasNext()) {
            r73 r73Var7 = (r73) it3.next();
            if (!r73Var7.c.isEmpty() && !r73Var7.b.isEmpty()) {
                arrayList2.add(r73Var7.a);
            }
        }
        throw new RuntimeException("Dependency cycle detected: " + Arrays.toString(arrayList2.toArray()));
    }
}
