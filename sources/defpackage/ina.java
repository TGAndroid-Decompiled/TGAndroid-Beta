package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
public final class ina extends vjb implements mt4 {
    public lna a;
    public dm7 b;

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        ?? vjbVar = new vjb(3, (kx2) obj3);
        vjbVar.a = (lna) obj;
        vjbVar.b = (dm7) obj2;
        return vjbVar.invokeSuspend(edc.a);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        e2f.b(obj);
        lna lnaVar = this.a;
        dm7 dm7Var = this.b;
        Set<kn8> keySet = dm7Var.a().keySet();
        ArrayList arrayList = new ArrayList(em2.c(keySet, 10));
        for (kn8 kn8Var : keySet) {
            arrayList.add(kn8Var.a);
        }
        Map<String, ?> all = lnaVar.a.getAll();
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
            LinkedHashSet linkedHashSet = lnaVar.b;
            if (linkedHashSet != null) {
                z = linkedHashSet.contains(key);
            }
            if (z) {
                linkedHashMap.put(next.getKey(), next.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(dn6.b(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key2 = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Set) {
                value = cm2.m((Iterable) value);
            }
            linkedHashMap2.put(key2, value);
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            if (!arrayList.contains((String) entry2.getKey())) {
                linkedHashMap3.put(entry2.getKey(), entry2.getValue());
            }
        }
        dm7 dm7Var2 = new dm7(new LinkedHashMap(dm7Var.a()), false);
        for (Map.Entry entry3 : linkedHashMap3.entrySet()) {
            String str = (String) entry3.getKey();
            Object value2 = entry3.getValue();
            if (value2 instanceof Boolean) {
                str.getClass();
                dm7Var2.d(new kn8(str), value2);
            } else if (value2 instanceof Float) {
                str.getClass();
                dm7Var2.d(new kn8(str), value2);
            } else if (value2 instanceof Integer) {
                str.getClass();
                dm7Var2.d(new kn8(str), value2);
            } else if (value2 instanceof Long) {
                str.getClass();
                dm7Var2.d(new kn8(str), value2);
            } else if (value2 instanceof String) {
                str.getClass();
                dm7Var2.d(new kn8(str), value2);
            } else if (value2 instanceof Set) {
                str.getClass();
                dm7Var2.d(new kn8(str), (Set) value2);
            }
        }
        return new dm7(new LinkedHashMap(dm7Var2.a()), true);
    }
}
