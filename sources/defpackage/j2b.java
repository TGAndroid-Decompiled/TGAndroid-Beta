package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
public final class j2b extends i0c implements s15 {
    public m2b a;
    public qx7 b;

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        ?? i0cVar = new i0c(3, (x13) obj3);
        i0cVar.a = (m2b) obj;
        i0cVar.b = (qx7) obj2;
        return i0cVar.invokeSuspend(nuc.a);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        jmf.b(obj);
        m2b m2bVar = this.a;
        qx7 qx7Var = this.b;
        Set<a19> keySet = qx7Var.a().keySet();
        ArrayList arrayList = new ArrayList(lq2.c(keySet, 10));
        for (a19 a19Var : keySet) {
            arrayList.add(a19Var.a);
        }
        Map<String, ?> all = m2bVar.a.getAll();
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
            LinkedHashSet linkedHashSet = m2bVar.b;
            if (linkedHashSet != null) {
                z = linkedHashSet.contains(key);
            }
            if (z) {
                linkedHashMap.put(next.getKey(), next.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(uy6.b(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key2 = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Set) {
                value = jq2.m((Iterable) value);
            }
            linkedHashMap2.put(key2, value);
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            if (!arrayList.contains((String) entry2.getKey())) {
                linkedHashMap3.put(entry2.getKey(), entry2.getValue());
            }
        }
        qx7 qx7Var2 = new qx7(new LinkedHashMap(qx7Var.a()), false);
        for (Map.Entry entry3 : linkedHashMap3.entrySet()) {
            String str = (String) entry3.getKey();
            Object value2 = entry3.getValue();
            if (value2 instanceof Boolean) {
                str.getClass();
                qx7Var2.d(new a19(str), value2);
            } else if (value2 instanceof Float) {
                str.getClass();
                qx7Var2.d(new a19(str), value2);
            } else if (value2 instanceof Integer) {
                str.getClass();
                qx7Var2.d(new a19(str), value2);
            } else if (value2 instanceof Long) {
                str.getClass();
                qx7Var2.d(new a19(str), value2);
            } else if (value2 instanceof String) {
                str.getClass();
                qx7Var2.d(new a19(str), value2);
            } else if (value2 instanceof Set) {
                str.getClass();
                qx7Var2.d(new a19(str), (Set) value2);
            }
        }
        return new qx7(new LinkedHashMap(qx7Var2.a()), true);
    }
}
