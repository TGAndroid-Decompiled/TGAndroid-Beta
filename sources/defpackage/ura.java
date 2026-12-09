package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
public final class ura extends lob implements vv4 {
    public xra a;
    public rp7 b;

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        ?? lobVar = new lob(3, (gz2) obj3);
        lobVar.a = (xra) obj;
        lobVar.b = (rp7) obj2;
        return lobVar.invokeSuspend(whc.a);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        f7f.b(obj);
        xra xraVar = this.a;
        rp7 rp7Var = this.b;
        Set<as8> keySet = rp7Var.a().keySet();
        ArrayList arrayList = new ArrayList(un2.c(keySet, 10));
        for (as8 as8Var : keySet) {
            arrayList.add(as8Var.a);
        }
        Map<String, ?> all = xraVar.a.getAll();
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
            LinkedHashSet linkedHashSet = xraVar.b;
            if (linkedHashSet != null) {
                z = linkedHashSet.contains(key);
            }
            if (z) {
                linkedHashMap.put(next.getKey(), next.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(sq6.b(linkedHashMap.size()));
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
        rp7 rp7Var2 = new rp7(new LinkedHashMap(rp7Var.a()), false);
        for (Map.Entry entry3 : linkedHashMap3.entrySet()) {
            String str = (String) entry3.getKey();
            Object value2 = entry3.getValue();
            if (value2 instanceof Boolean) {
                str.getClass();
                rp7Var2.d(new as8(str), value2);
            } else if (value2 instanceof Float) {
                str.getClass();
                rp7Var2.d(new as8(str), value2);
            } else if (value2 instanceof Integer) {
                str.getClass();
                rp7Var2.d(new as8(str), value2);
            } else if (value2 instanceof Long) {
                str.getClass();
                rp7Var2.d(new as8(str), value2);
            } else if (value2 instanceof String) {
                str.getClass();
                rp7Var2.d(new as8(str), value2);
            } else if (value2 instanceof Set) {
                str.getClass();
                rp7Var2.d(new as8(str), (Set) value2);
            }
        }
        return new rp7(new LinkedHashMap(rp7Var2.a()), true);
    }
}
