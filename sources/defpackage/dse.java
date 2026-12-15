package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
public abstract class dse {
    public static void a(ArrayList arrayList) {
        boolean z;
        HashMap hashMap = new HashMap(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            qs2 qs2Var = (qs2) obj;
            m83 m83Var = new m83(qs2Var);
            for (m99 m99Var : qs2Var.b) {
                boolean z2 = qs2Var.e;
                n83 n83Var = new n83(m99Var, z2);
                if (!hashMap.containsKey(n83Var)) {
                    hashMap.put(n83Var, new HashSet());
                }
                Set set = (Set) hashMap.get(n83Var);
                if (!set.isEmpty() && !z2) {
                    throw new IllegalArgumentException("Multiple components provide " + m99Var + ".");
                }
                set.add(m83Var);
            }
        }
        for (Set<m83> set2 : hashMap.values()) {
            for (m83 m83Var2 : set2) {
                for (lh3 lh3Var : m83Var2.a.c) {
                    if (lh3Var.c == 0) {
                        m99 m99Var2 = lh3Var.a;
                        if (lh3Var.b == 2) {
                            z = true;
                        } else {
                            z = false;
                        }
                        Set<m83> set3 = (Set) hashMap.get(new n83(m99Var2, z));
                        if (set3 != null) {
                            for (m83 m83Var3 : set3) {
                                m83Var2.b.add(m83Var3);
                                m83Var3.c.add(m83Var2);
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
            m83 m83Var4 = (m83) it.next();
            if (m83Var4.c.isEmpty()) {
                hashSet2.add(m83Var4);
            }
        }
        while (!hashSet2.isEmpty()) {
            m83 m83Var5 = (m83) hashSet2.iterator().next();
            hashSet2.remove(m83Var5);
            i++;
            Iterator it2 = m83Var5.b.iterator();
            while (it2.hasNext()) {
                m83 m83Var6 = (m83) it2.next();
                m83Var6.c.remove(m83Var5);
                if (m83Var6.c.isEmpty()) {
                    hashSet2.add(m83Var6);
                }
            }
        }
        if (i == arrayList.size()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it3 = hashSet.iterator();
        while (it3.hasNext()) {
            m83 m83Var7 = (m83) it3.next();
            if (!m83Var7.c.isEmpty() && !m83Var7.b.isEmpty()) {
                arrayList2.add(m83Var7.a);
            }
        }
        throw new RuntimeException("Dependency cycle detected: " + Arrays.toString(arrayList2.toArray()));
    }
}
