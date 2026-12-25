package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
public final class j1b extends bzb implements q15 {
    public m1b a;
    public cx7 b;

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        ?? bzbVar = new bzb(3, (v13) obj3);
        bzbVar.a = (m1b) obj;
        bzbVar.b = (cx7) obj2;
        return bzbVar.invokeSuspend(etc.a);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        blf.b(obj);
        m1b m1bVar = this.a;
        cx7 cx7Var = this.b;
        Set<b09> keySet = cx7Var.a().keySet();
        ArrayList arrayList = new ArrayList(jq2.c(keySet, 10));
        for (b09 b09Var : keySet) {
            arrayList.add(b09Var.a);
        }
        Map<String, ?> all = m1bVar.a.getAll();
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
            LinkedHashSet linkedHashSet = m1bVar.b;
            if (linkedHashSet != null) {
                z = linkedHashSet.contains(key);
            }
            if (z) {
                linkedHashMap.put(next.getKey(), next.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(fy6.b(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key2 = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Set) {
                value = hq2.m((Iterable) value);
            }
            linkedHashMap2.put(key2, value);
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            if (!arrayList.contains((String) entry2.getKey())) {
                linkedHashMap3.put(entry2.getKey(), entry2.getValue());
            }
        }
        cx7 cx7Var2 = new cx7(new LinkedHashMap(cx7Var.a()), false);
        for (Map.Entry entry3 : linkedHashMap3.entrySet()) {
            String str = (String) entry3.getKey();
            Object value2 = entry3.getValue();
            if (value2 instanceof Boolean) {
                str.getClass();
                cx7Var2.d(new b09(str), value2);
            } else if (value2 instanceof Float) {
                str.getClass();
                cx7Var2.d(new b09(str), value2);
            } else if (value2 instanceof Integer) {
                str.getClass();
                cx7Var2.d(new b09(str), value2);
            } else if (value2 instanceof Long) {
                str.getClass();
                cx7Var2.d(new b09(str), value2);
            } else if (value2 instanceof String) {
                str.getClass();
                cx7Var2.d(new b09(str), value2);
            } else if (value2 instanceof Set) {
                str.getClass();
                cx7Var2.d(new b09(str), (Set) value2);
            }
        }
        return new cx7(new LinkedHashMap(cx7Var2.a()), true);
    }
}
