package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
public final class dpa extends tlb implements bv4 {
    public gpa a;
    public sn7 b;

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        ?? tlbVar = new tlb(3, (wy2) obj3);
        tlbVar.a = (gpa) obj;
        tlbVar.b = (sn7) obj2;
        return tlbVar.invokeSuspend(ffc.a);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        j4f.b(obj);
        gpa gpaVar = this.a;
        sn7 sn7Var = this.b;
        Set<ep8> keySet = sn7Var.a().keySet();
        ArrayList arrayList = new ArrayList(ln2.c(keySet, 10));
        for (ep8 ep8Var : keySet) {
            arrayList.add(ep8Var.a);
        }
        Map<String, ?> all = gpaVar.a.getAll();
        all.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<Map.Entry<String, ?>> it = all.entrySet().iterator();
        while (true) {
            boolean z = true;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry<String, ?> next = it.next();
            String key = next.getKey();
            LinkedHashSet linkedHashSet = gpaVar.b;
            if (linkedHashSet != null) {
                z = linkedHashSet.contains(key);
            }
            if (z) {
                linkedHashMap.put(next.getKey(), next.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(to6.b(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key2 = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Set) {
                value = jn2.m((Iterable) value);
            }
            linkedHashMap2.put(key2, value);
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            if (!arrayList.contains((String) entry2.getKey())) {
                linkedHashMap3.put(entry2.getKey(), entry2.getValue());
            }
        }
        sn7 sn7Var2 = new sn7(new LinkedHashMap(sn7Var.a()), false);
        for (Map.Entry entry3 : linkedHashMap3.entrySet()) {
            String str = (String) entry3.getKey();
            Object value2 = entry3.getValue();
            if (value2 instanceof Boolean) {
                str.getClass();
                sn7Var2.d(new ep8(str), value2);
            } else if (value2 instanceof Float) {
                str.getClass();
                sn7Var2.d(new ep8(str), value2);
            } else if (value2 instanceof Integer) {
                str.getClass();
                sn7Var2.d(new ep8(str), value2);
            } else if (value2 instanceof Long) {
                str.getClass();
                sn7Var2.d(new ep8(str), value2);
            } else if (value2 instanceof String) {
                str.getClass();
                sn7Var2.d(new ep8(str), value2);
            } else if (value2 instanceof Set) {
                str.getClass();
                sn7Var2.d(new ep8(str), (Set) value2);
            }
        }
        return new sn7(new LinkedHashMap(sn7Var2.a()), true);
    }
}
