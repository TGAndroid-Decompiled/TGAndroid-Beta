package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
public abstract class r4f {
    public static void a(ArrayList arrayList) {
        boolean z;
        HashMap hashMap = new HashMap(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            wu2 wu2Var = (wu2) obj;
            ua3 ua3Var = new ua3(wu2Var);
            for (eh9 eh9Var : wu2Var.b) {
                boolean z2 = wu2Var.e;
                va3 va3Var = new va3(eh9Var, z2);
                if (!hashMap.containsKey(va3Var)) {
                    hashMap.put(va3Var, new HashSet());
                }
                Set set = (Set) hashMap.get(va3Var);
                if (!set.isEmpty() && !z2) {
                    throw new IllegalArgumentException("Multiple components provide " + eh9Var + ".");
                }
                set.add(ua3Var);
            }
        }
        for (Set<ua3> set2 : hashMap.values()) {
            for (ua3 ua3Var2 : set2) {
                for (dl3 dl3Var : ua3Var2.a.c) {
                    if (dl3Var.c == 0) {
                        eh9 eh9Var2 = dl3Var.a;
                        if (dl3Var.b == 2) {
                            z = true;
                        } else {
                            z = false;
                        }
                        Set<ua3> set3 = (Set) hashMap.get(new va3(eh9Var2, z));
                        if (set3 != null) {
                            for (ua3 ua3Var3 : set3) {
                                ua3Var2.b.add(ua3Var3);
                                ua3Var3.c.add(ua3Var2);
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
            ua3 ua3Var4 = (ua3) it.next();
            if (ua3Var4.c.isEmpty()) {
                hashSet2.add(ua3Var4);
            }
        }
        while (!hashSet2.isEmpty()) {
            ua3 ua3Var5 = (ua3) hashSet2.iterator().next();
            hashSet2.remove(ua3Var5);
            i++;
            Iterator it2 = ua3Var5.b.iterator();
            while (it2.hasNext()) {
                ua3 ua3Var6 = (ua3) it2.next();
                ua3Var6.c.remove(ua3Var5);
                if (ua3Var6.c.isEmpty()) {
                    hashSet2.add(ua3Var6);
                }
            }
        }
        if (i == arrayList.size()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it3 = hashSet.iterator();
        while (it3.hasNext()) {
            ua3 ua3Var7 = (ua3) it3.next();
            if (!ua3Var7.c.isEmpty() && !ua3Var7.b.isEmpty()) {
                arrayList2.add(ua3Var7.a);
            }
        }
        throw new RuntimeException("Dependency cycle detected: " + Arrays.toString(arrayList2.toArray()));
    }
}
