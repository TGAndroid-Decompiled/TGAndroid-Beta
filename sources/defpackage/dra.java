package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
public final class dra extends dob implements mx4 {
    public gra a;
    public iq7 b;

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        ?? dobVar = new dob(3, (uy2) obj3);
        dobVar.a = (gra) obj;
        dobVar.b = (iq7) obj2;
        return dobVar.invokeSuspend(j4f.a);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        gwh.b(obj);
        gra graVar = this.a;
        iq7 iq7Var = this.b;
        Set<ms8> keySet = iq7Var.a().keySet();
        ArrayList arrayList = new ArrayList(on2.c(keySet, 10));
        for (ms8 ms8Var : keySet) {
            arrayList.add(ms8Var.a);
        }
        Map<String, ?> all = graVar.a.getAll();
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
            LinkedHashSet linkedHashSet = graVar.b;
            if (linkedHashSet != null) {
                z = linkedHashSet.contains(key);
            }
            if (z) {
                linkedHashMap.put(next.getKey(), next.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(pr6.b(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key2 = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Set) {
                value = mn2.m((Iterable) value);
            }
            linkedHashMap2.put(key2, value);
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            if (!arrayList.contains((String) entry2.getKey())) {
                linkedHashMap3.put(entry2.getKey(), entry2.getValue());
            }
        }
        iq7 iq7Var2 = new iq7(new LinkedHashMap(iq7Var.a()), false);
        for (Map.Entry entry3 : linkedHashMap3.entrySet()) {
            String str = (String) entry3.getKey();
            Object value2 = entry3.getValue();
            if (value2 instanceof Boolean) {
                str.getClass();
                iq7Var2.d(new ms8(str), value2);
            } else if (value2 instanceof Float) {
                str.getClass();
                iq7Var2.d(new ms8(str), value2);
            } else if (value2 instanceof Integer) {
                str.getClass();
                iq7Var2.d(new ms8(str), value2);
            } else if (value2 instanceof Long) {
                str.getClass();
                iq7Var2.d(new ms8(str), value2);
            } else if (value2 instanceof String) {
                str.getClass();
                iq7Var2.d(new ms8(str), value2);
            } else if (value2 instanceof Set) {
                str.getClass();
                iq7Var2.d(new ms8(str), (Set) value2);
            }
        }
        return new iq7(new LinkedHashMap(iq7Var2.a()), true);
    }
}
