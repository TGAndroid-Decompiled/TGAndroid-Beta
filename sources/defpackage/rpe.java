package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
public abstract class rpe {
    public static void a(ArrayList arrayList) {
        boolean z;
        HashMap hashMap = new HashMap(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            fs2 fs2Var = (fs2) obj;
            a83 a83Var = new a83(fs2Var);
            for (r89 r89Var : fs2Var.b) {
                boolean z2 = fs2Var.e;
                b83 b83Var = new b83(r89Var, z2);
                if (!hashMap.containsKey(b83Var)) {
                    hashMap.put(b83Var, new HashSet());
                }
                Set set = (Set) hashMap.get(b83Var);
                if (!set.isEmpty() && !z2) {
                    throw new IllegalArgumentException("Multiple components provide " + r89Var + ".");
                }
                set.add(a83Var);
            }
        }
        for (Set<a83> set2 : hashMap.values()) {
            for (a83 a83Var2 : set2) {
                for (ah3 ah3Var : a83Var2.a.c) {
                    if (ah3Var.c == 0) {
                        r89 r89Var2 = ah3Var.a;
                        if (ah3Var.b == 2) {
                            z = true;
                        } else {
                            z = false;
                        }
                        Set<a83> set3 = (Set) hashMap.get(new b83(r89Var2, z));
                        if (set3 != null) {
                            for (a83 a83Var3 : set3) {
                                a83Var2.b.add(a83Var3);
                                a83Var3.c.add(a83Var2);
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
            a83 a83Var4 = (a83) it.next();
            if (a83Var4.c.isEmpty()) {
                hashSet2.add(a83Var4);
            }
        }
        while (!hashSet2.isEmpty()) {
            a83 a83Var5 = (a83) hashSet2.iterator().next();
            hashSet2.remove(a83Var5);
            i++;
            Iterator it2 = a83Var5.b.iterator();
            while (it2.hasNext()) {
                a83 a83Var6 = (a83) it2.next();
                a83Var6.c.remove(a83Var5);
                if (a83Var6.c.isEmpty()) {
                    hashSet2.add(a83Var6);
                }
            }
        }
        if (i == arrayList.size()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it3 = hashSet.iterator();
        while (it3.hasNext()) {
            a83 a83Var7 = (a83) it3.next();
            if (!a83Var7.c.isEmpty() && !a83Var7.b.isEmpty()) {
                arrayList2.add(a83Var7.a);
            }
        }
        throw new RuntimeException("Dependency cycle detected: " + Arrays.toString(arrayList2.toArray()));
    }
}
