package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
public abstract class soe {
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
            q73 q73Var = new q73(wr2Var);
            for (c79 c79Var : wr2Var.b) {
                boolean z2 = wr2Var.e;
                r73 r73Var = new r73(c79Var, z2);
                if (!hashMap.containsKey(r73Var)) {
                    hashMap.put(r73Var, new HashSet());
                }
                Set set = (Set) hashMap.get(r73Var);
                if (!set.isEmpty() && !z2) {
                    throw new IllegalArgumentException("Multiple components provide " + c79Var + ".");
                }
                set.add(q73Var);
            }
        }
        for (Set<q73> set2 : hashMap.values()) {
            for (q73 q73Var2 : set2) {
                for (pg3 pg3Var : q73Var2.a.c) {
                    if (pg3Var.c == 0) {
                        c79 c79Var2 = pg3Var.a;
                        if (pg3Var.b == 2) {
                            z = true;
                        } else {
                            z = false;
                        }
                        Set<q73> set3 = (Set) hashMap.get(new r73(c79Var2, z));
                        if (set3 != null) {
                            for (q73 q73Var3 : set3) {
                                q73Var2.b.add(q73Var3);
                                q73Var3.c.add(q73Var2);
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
            q73 q73Var4 = (q73) it.next();
            if (q73Var4.c.isEmpty()) {
                hashSet2.add(q73Var4);
            }
        }
        while (!hashSet2.isEmpty()) {
            q73 q73Var5 = (q73) hashSet2.iterator().next();
            hashSet2.remove(q73Var5);
            i++;
            Iterator it2 = q73Var5.b.iterator();
            while (it2.hasNext()) {
                q73 q73Var6 = (q73) it2.next();
                q73Var6.c.remove(q73Var5);
                if (q73Var6.c.isEmpty()) {
                    hashSet2.add(q73Var6);
                }
            }
        }
        if (i == arrayList.size()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it3 = hashSet.iterator();
        while (it3.hasNext()) {
            q73 q73Var7 = (q73) it3.next();
            if (!q73Var7.c.isEmpty() && !q73Var7.b.isEmpty()) {
                arrayList2.add(q73Var7.a);
            }
        }
        throw new RuntimeException("Dependency cycle detected: " + Arrays.toString(arrayList2.toArray()));
    }
}
