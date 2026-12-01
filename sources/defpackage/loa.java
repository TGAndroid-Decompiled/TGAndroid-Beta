package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
public final class loa extends xkb implements iu4 {
    public ooa a;
    public cn7 b;

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        ?? xkbVar = new xkb(3, (dy2) obj3);
        xkbVar.a = (ooa) obj;
        xkbVar.b = (cn7) obj2;
        return xkbVar.invokeSuspend(gec.a);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        i3f.b(obj);
        ooa ooaVar = this.a;
        cn7 cn7Var = this.b;
        Set<mo8> keySet = cn7Var.a().keySet();
        ArrayList arrayList = new ArrayList(xm2.c(keySet, 10));
        for (mo8 mo8Var : keySet) {
            arrayList.add(mo8Var.a);
        }
        Map<String, ?> all = ooaVar.a.getAll();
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
            LinkedHashSet linkedHashSet = ooaVar.b;
            if (linkedHashSet != null) {
                z = linkedHashSet.contains(key);
            }
            if (z) {
                linkedHashMap.put(next.getKey(), next.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(ao6.b(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key2 = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Set) {
                value = vm2.m((Iterable) value);
            }
            linkedHashMap2.put(key2, value);
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            if (!arrayList.contains((String) entry2.getKey())) {
                linkedHashMap3.put(entry2.getKey(), entry2.getValue());
            }
        }
        cn7 cn7Var2 = new cn7(new LinkedHashMap(cn7Var.a()), false);
        for (Map.Entry entry3 : linkedHashMap3.entrySet()) {
            String str = (String) entry3.getKey();
            Object value2 = entry3.getValue();
            if (value2 instanceof Boolean) {
                str.getClass();
                cn7Var2.d(new mo8(str), value2);
            } else if (value2 instanceof Float) {
                str.getClass();
                cn7Var2.d(new mo8(str), value2);
            } else if (value2 instanceof Integer) {
                str.getClass();
                cn7Var2.d(new mo8(str), value2);
            } else if (value2 instanceof Long) {
                str.getClass();
                cn7Var2.d(new mo8(str), value2);
            } else if (value2 instanceof String) {
                str.getClass();
                cn7Var2.d(new mo8(str), value2);
            } else if (value2 instanceof Set) {
                str.getClass();
                cn7Var2.d(new mo8(str), (Set) value2);
            }
        }
        return new cn7(new LinkedHashMap(cn7Var2.a()), true);
    }
}
