package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
public abstract class lje {
    public static void a(ArrayList arrayList) {
        boolean z;
        HashMap hashMap = new HashMap(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            lr2 lr2Var = (lr2) obj;
            y63 y63Var = new y63(lr2Var);
            for (z29 z29Var : lr2Var.b) {
                boolean z2 = lr2Var.e;
                z63 z63Var = new z63(z29Var, z2);
                if (!hashMap.containsKey(z63Var)) {
                    hashMap.put(z63Var, new HashSet());
                }
                Set set = (Set) hashMap.get(z63Var);
                if (!set.isEmpty() && !z2) {
                    throw new IllegalArgumentException("Multiple components provide " + z29Var + ".");
                }
                set.add(y63Var);
            }
        }
        for (Set<y63> set2 : hashMap.values()) {
            for (y63 y63Var2 : set2) {
                for (zf3 zf3Var : y63Var2.a.c) {
                    if (zf3Var.c == 0) {
                        z29 z29Var2 = zf3Var.a;
                        if (zf3Var.b == 2) {
                            z = true;
                        } else {
                            z = false;
                        }
                        Set<y63> set3 = (Set) hashMap.get(new z63(z29Var2, z));
                        if (set3 != null) {
                            for (y63 y63Var3 : set3) {
                                y63Var2.b.add(y63Var3);
                                y63Var3.c.add(y63Var2);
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
            y63 y63Var4 = (y63) it.next();
            if (y63Var4.c.isEmpty()) {
                hashSet2.add(y63Var4);
            }
        }
        while (!hashSet2.isEmpty()) {
            y63 y63Var5 = (y63) hashSet2.iterator().next();
            hashSet2.remove(y63Var5);
            i++;
            Iterator it2 = y63Var5.b.iterator();
            while (it2.hasNext()) {
                y63 y63Var6 = (y63) it2.next();
                y63Var6.c.remove(y63Var5);
                if (y63Var6.c.isEmpty()) {
                    hashSet2.add(y63Var6);
                }
            }
        }
        if (i == arrayList.size()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it3 = hashSet.iterator();
        while (it3.hasNext()) {
            y63 y63Var7 = (y63) it3.next();
            if (!y63Var7.c.isEmpty() && !y63Var7.b.isEmpty()) {
                arrayList2.add(y63Var7.a);
            }
        }
        throw new RuntimeException("Dependency cycle detected: " + Arrays.toString(arrayList2.toArray()));
    }
}
