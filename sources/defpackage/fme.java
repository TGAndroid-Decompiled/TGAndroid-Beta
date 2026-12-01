package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
public abstract class fme {
    public static void a(ArrayList arrayList) {
        boolean z;
        HashMap hashMap = new HashMap(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ir2 ir2Var = (ir2) obj;
            x63 x63Var = new x63(ir2Var);
            for (c59 c59Var : ir2Var.b) {
                boolean z2 = ir2Var.e;
                y63 y63Var = new y63(c59Var, z2);
                if (!hashMap.containsKey(y63Var)) {
                    hashMap.put(y63Var, new HashSet());
                }
                Set set = (Set) hashMap.get(y63Var);
                if (!set.isEmpty() && !z2) {
                    throw new IllegalArgumentException("Multiple components provide " + c59Var + ".");
                }
                set.add(x63Var);
            }
        }
        for (Set<x63> set2 : hashMap.values()) {
            for (x63 x63Var2 : set2) {
                for (wf3 wf3Var : x63Var2.a.c) {
                    if (wf3Var.c == 0) {
                        c59 c59Var2 = wf3Var.a;
                        if (wf3Var.b == 2) {
                            z = true;
                        } else {
                            z = false;
                        }
                        Set<x63> set3 = (Set) hashMap.get(new y63(c59Var2, z));
                        if (set3 != null) {
                            for (x63 x63Var3 : set3) {
                                x63Var2.b.add(x63Var3);
                                x63Var3.c.add(x63Var2);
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
            x63 x63Var4 = (x63) it.next();
            if (x63Var4.c.isEmpty()) {
                hashSet2.add(x63Var4);
            }
        }
        while (!hashSet2.isEmpty()) {
            x63 x63Var5 = (x63) hashSet2.iterator().next();
            hashSet2.remove(x63Var5);
            i++;
            Iterator it2 = x63Var5.b.iterator();
            while (it2.hasNext()) {
                x63 x63Var6 = (x63) it2.next();
                x63Var6.c.remove(x63Var5);
                if (x63Var6.c.isEmpty()) {
                    hashSet2.add(x63Var6);
                }
            }
        }
        if (i == arrayList.size()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it3 = hashSet.iterator();
        while (it3.hasNext()) {
            x63 x63Var7 = (x63) it3.next();
            if (!x63Var7.c.isEmpty() && !x63Var7.b.isEmpty()) {
                arrayList2.add(x63Var7.a);
            }
        }
        throw new RuntimeException("Dependency cycle detected: " + Arrays.toString(arrayList2.toArray()));
    }
}
