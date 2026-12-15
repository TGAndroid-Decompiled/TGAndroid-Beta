package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
public final class cta extends fqb implements lw4 {
    public fta a;
    public gq7 b;

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        ?? fqbVar = new fqb(3, (qz2) obj3);
        fqbVar.a = (fta) obj;
        fqbVar.b = (gq7) obj2;
        return fqbVar.invokeSuspend(qjc.a);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        e9f.b(obj);
        fta ftaVar = this.a;
        gq7 gq7Var = this.b;
        Set<ws8> keySet = gq7Var.a().keySet();
        ArrayList arrayList = new ArrayList(go2.c(keySet, 10));
        for (ws8 ws8Var : keySet) {
            arrayList.add(ws8Var.a);
        }
        Map<String, ?> all = ftaVar.a.getAll();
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
            LinkedHashSet linkedHashSet = ftaVar.b;
            if (linkedHashSet != null) {
                z = linkedHashSet.contains(key);
            }
            if (z) {
                linkedHashMap.put(next.getKey(), next.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(qr6.b(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key2 = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Set) {
                value = eo2.m((Iterable) value);
            }
            linkedHashMap2.put(key2, value);
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            if (!arrayList.contains((String) entry2.getKey())) {
                linkedHashMap3.put(entry2.getKey(), entry2.getValue());
            }
        }
        gq7 gq7Var2 = new gq7(new LinkedHashMap(gq7Var.a()), false);
        for (Map.Entry entry3 : linkedHashMap3.entrySet()) {
            String str = (String) entry3.getKey();
            Object value2 = entry3.getValue();
            if (value2 instanceof Boolean) {
                str.getClass();
                gq7Var2.d(new ws8(str), value2);
            } else if (value2 instanceof Float) {
                str.getClass();
                gq7Var2.d(new ws8(str), value2);
            } else if (value2 instanceof Integer) {
                str.getClass();
                gq7Var2.d(new ws8(str), value2);
            } else if (value2 instanceof Long) {
                str.getClass();
                gq7Var2.d(new ws8(str), value2);
            } else if (value2 instanceof String) {
                str.getClass();
                gq7Var2.d(new ws8(str), value2);
            } else if (value2 instanceof Set) {
                str.getClass();
                gq7Var2.d(new ws8(str), (Set) value2);
            }
        }
        return new gq7(new LinkedHashMap(gq7Var2.a()), true);
    }
}
