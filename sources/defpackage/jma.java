package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
public final class jma extends yib implements mt4 {
    public nma a;
    public wl7 b;

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        ?? yibVar = new yib(3, (fy2) obj3);
        yibVar.a = (nma) obj;
        yibVar.b = (wl7) obj2;
        return yibVar.invokeSuspend(icc.a);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        w0f.b(obj);
        nma nmaVar = this.a;
        wl7 wl7Var = this.b;
        Set<lm8> keySet = wl7Var.a().keySet();
        ArrayList arrayList = new ArrayList(bn2.c(keySet, 10));
        for (lm8 lm8Var : keySet) {
            arrayList.add(lm8Var.a);
        }
        Map<String, ?> all = nmaVar.a.getAll();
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
            LinkedHashSet linkedHashSet = nmaVar.b;
            if (linkedHashSet != null) {
                z = linkedHashSet.contains(key);
            }
            if (z) {
                linkedHashMap.put(next.getKey(), next.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(um6.b(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key2 = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Set) {
                value = zm2.m((Iterable) value);
            }
            linkedHashMap2.put(key2, value);
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            if (!arrayList.contains((String) entry2.getKey())) {
                linkedHashMap3.put(entry2.getKey(), entry2.getValue());
            }
        }
        wl7 wl7Var2 = new wl7(new LinkedHashMap(wl7Var.a()), false);
        for (Map.Entry entry3 : linkedHashMap3.entrySet()) {
            String str = (String) entry3.getKey();
            Object value2 = entry3.getValue();
            if (value2 instanceof Boolean) {
                str.getClass();
                wl7Var2.d(new lm8(str), value2);
            } else if (value2 instanceof Float) {
                str.getClass();
                wl7Var2.d(new lm8(str), value2);
            } else if (value2 instanceof Integer) {
                str.getClass();
                wl7Var2.d(new lm8(str), value2);
            } else if (value2 instanceof Long) {
                str.getClass();
                wl7Var2.d(new lm8(str), value2);
            } else if (value2 instanceof String) {
                str.getClass();
                wl7Var2.d(new lm8(str), value2);
            } else if (value2 instanceof Set) {
                str.getClass();
                wl7Var2.d(new lm8(str), (Set) value2);
            }
        }
        return new wl7(new LinkedHashMap(wl7Var2.a()), true);
    }
}
