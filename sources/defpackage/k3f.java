package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
public abstract class k3f {
    public static void a(ArrayList arrayList) {
        boolean z;
        HashMap hashMap = new HashMap(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            vt2 vt2Var = (vt2) obj;
            s93 s93Var = new s93(vt2Var);
            for (kg9 kg9Var : vt2Var.b) {
                boolean z2 = vt2Var.e;
                t93 t93Var = new t93(kg9Var, z2);
                if (!hashMap.containsKey(t93Var)) {
                    hashMap.put(t93Var, new HashSet());
                }
                Set set = (Set) hashMap.get(t93Var);
                if (!set.isEmpty() && !z2) {
                    throw new IllegalArgumentException("Multiple components provide " + kg9Var + ".");
                }
                set.add(s93Var);
            }
        }
        for (Set<s93> set2 : hashMap.values()) {
            for (s93 s93Var2 : set2) {
                for (ak3 ak3Var : s93Var2.a.c) {
                    if (ak3Var.c == 0) {
                        kg9 kg9Var2 = ak3Var.a;
                        if (ak3Var.b == 2) {
                            z = true;
                        } else {
                            z = false;
                        }
                        Set<s93> set3 = (Set) hashMap.get(new t93(kg9Var2, z));
                        if (set3 != null) {
                            for (s93 s93Var3 : set3) {
                                s93Var2.b.add(s93Var3);
                                s93Var3.c.add(s93Var2);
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
            s93 s93Var4 = (s93) it.next();
            if (s93Var4.c.isEmpty()) {
                hashSet2.add(s93Var4);
            }
        }
        while (!hashSet2.isEmpty()) {
            s93 s93Var5 = (s93) hashSet2.iterator().next();
            hashSet2.remove(s93Var5);
            i++;
            Iterator it2 = s93Var5.b.iterator();
            while (it2.hasNext()) {
                s93 s93Var6 = (s93) it2.next();
                s93Var6.c.remove(s93Var5);
                if (s93Var6.c.isEmpty()) {
                    hashSet2.add(s93Var6);
                }
            }
        }
        if (i == arrayList.size()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it3 = hashSet.iterator();
        while (it3.hasNext()) {
            s93 s93Var7 = (s93) it3.next();
            if (!s93Var7.c.isEmpty() && !s93Var7.b.isEmpty()) {
                arrayList2.add(s93Var7.a);
            }
        }
        throw new RuntimeException("Dependency cycle detected: " + Arrays.toString(arrayList2.toArray()));
    }
}
