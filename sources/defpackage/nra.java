package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
public final class nra extends hob implements tv4 {
    public qra a;
    public ep7 b;

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        ?? hobVar = new hob(3, (dz2) obj3);
        hobVar.a = (qra) obj;
        hobVar.b = (ep7) obj2;
        return hobVar.invokeSuspend(mhc.a);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        w6f.b(obj);
        qra qraVar = this.a;
        ep7 ep7Var = this.b;
        Set<qr8> keySet = ep7Var.a().keySet();
        ArrayList arrayList = new ArrayList(un2.c(keySet, 10));
        for (qr8 qr8Var : keySet) {
            arrayList.add(qr8Var.a);
        }
        Map<String, ?> all = qraVar.a.getAll();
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
            LinkedHashSet linkedHashSet = qraVar.b;
            if (linkedHashSet != null) {
                z = linkedHashSet.contains(key);
            }
            if (z) {
                linkedHashMap.put(next.getKey(), next.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(rq6.b(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key2 = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Set) {
                value = sn2.m((Iterable) value);
            }
            linkedHashMap2.put(key2, value);
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            if (!arrayList.contains((String) entry2.getKey())) {
                linkedHashMap3.put(entry2.getKey(), entry2.getValue());
            }
        }
        ep7 ep7Var2 = new ep7(new LinkedHashMap(ep7Var.a()), false);
        for (Map.Entry entry3 : linkedHashMap3.entrySet()) {
            String str = (String) entry3.getKey();
            Object value2 = entry3.getValue();
            if (value2 instanceof Boolean) {
                str.getClass();
                ep7Var2.d(new qr8(str), value2);
            } else if (value2 instanceof Float) {
                str.getClass();
                ep7Var2.d(new qr8(str), value2);
            } else if (value2 instanceof Integer) {
                str.getClass();
                ep7Var2.d(new qr8(str), value2);
            } else if (value2 instanceof Long) {
                str.getClass();
                ep7Var2.d(new qr8(str), value2);
            } else if (value2 instanceof String) {
                str.getClass();
                ep7Var2.d(new qr8(str), value2);
            } else if (value2 instanceof Set) {
                str.getClass();
                ep7Var2.d(new qr8(str), (Set) value2);
            }
        }
        return new ep7(new LinkedHashMap(ep7Var2.a()), true);
    }
}
