package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
public abstract class tjh {
    public static void a(ArrayList arrayList) {
        boolean z;
        HashMap hashMap = new HashMap(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            cs2 cs2Var = (cs2) obj;
            s73 s73Var = new s73(cs2Var);
            for (sa9 sa9Var : cs2Var.b) {
                boolean z2 = cs2Var.e;
                t73 t73Var = new t73(sa9Var, z2);
                if (!hashMap.containsKey(t73Var)) {
                    hashMap.put(t73Var, new HashSet());
                }
                Set set = (Set) hashMap.get(t73Var);
                if (!set.isEmpty() && !z2) {
                    throw new IllegalArgumentException("Multiple components provide " + sa9Var + ".");
                }
                set.add(s73Var);
            }
        }
        for (Set<s73> set2 : hashMap.values()) {
            for (s73 s73Var2 : set2) {
                for (ci3 ci3Var : s73Var2.a.c) {
                    if (ci3Var.c == 0) {
                        sa9 sa9Var2 = ci3Var.a;
                        if (ci3Var.b == 2) {
                            z = true;
                        } else {
                            z = false;
                        }
                        Set<s73> set3 = (Set) hashMap.get(new t73(sa9Var2, z));
                        if (set3 != null) {
                            for (s73 s73Var3 : set3) {
                                s73Var2.b.add(s73Var3);
                                s73Var3.c.add(s73Var2);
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
            s73 s73Var4 = (s73) it.next();
            if (s73Var4.c.isEmpty()) {
                hashSet2.add(s73Var4);
            }
        }
        while (!hashSet2.isEmpty()) {
            s73 s73Var5 = (s73) hashSet2.iterator().next();
            hashSet2.remove(s73Var5);
            i++;
            Iterator it2 = s73Var5.b.iterator();
            while (it2.hasNext()) {
                s73 s73Var6 = (s73) it2.next();
                s73Var6.c.remove(s73Var5);
                if (s73Var6.c.isEmpty()) {
                    hashSet2.add(s73Var6);
                }
            }
        }
        if (i == arrayList.size()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it3 = hashSet.iterator();
        while (it3.hasNext()) {
            s73 s73Var7 = (s73) it3.next();
            if (!s73Var7.c.isEmpty() && !s73Var7.b.isEmpty()) {
                arrayList2.add(s73Var7.a);
            }
        }
        throw new RuntimeException("Dependency cycle detected: " + Arrays.toString(arrayList2.toArray()));
    }
}
