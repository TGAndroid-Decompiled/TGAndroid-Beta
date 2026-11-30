package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
public final class bma extends oib implements ht4 {
    public ema a;
    public bl7 b;

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        ?? oibVar = new oib(3, (ix2) obj3);
        oibVar.a = (ema) obj;
        oibVar.b = (bl7) obj2;
        return oibVar.invokeSuspend(xbc.a);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        k0f.b(obj);
        ema emaVar = this.a;
        bl7 bl7Var = this.b;
        Set<bm8> keySet = bl7Var.a().keySet();
        ArrayList arrayList = new ArrayList(dm2.c(keySet, 10));
        for (bm8 bm8Var : keySet) {
            arrayList.add(bm8Var.a);
        }
        Map<String, ?> all = emaVar.a.getAll();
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
            LinkedHashSet linkedHashSet = emaVar.b;
            if (linkedHashSet != null) {
                z = linkedHashSet.contains(key);
            }
            if (z) {
                linkedHashMap.put(next.getKey(), next.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(zl6.b(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key2 = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Set) {
                value = bm2.m((Iterable) value);
            }
            linkedHashMap2.put(key2, value);
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            if (!arrayList.contains((String) entry2.getKey())) {
                linkedHashMap3.put(entry2.getKey(), entry2.getValue());
            }
        }
        bl7 bl7Var2 = new bl7(new LinkedHashMap(bl7Var.a()), false);
        for (Map.Entry entry3 : linkedHashMap3.entrySet()) {
            String str = (String) entry3.getKey();
            Object value2 = entry3.getValue();
            if (value2 instanceof Boolean) {
                str.getClass();
                bl7Var2.d(new bm8(str), value2);
            } else if (value2 instanceof Float) {
                str.getClass();
                bl7Var2.d(new bm8(str), value2);
            } else if (value2 instanceof Integer) {
                str.getClass();
                bl7Var2.d(new bm8(str), value2);
            } else if (value2 instanceof Long) {
                str.getClass();
                bl7Var2.d(new bm8(str), value2);
            } else if (value2 instanceof String) {
                str.getClass();
                bl7Var2.d(new bm8(str), value2);
            } else if (value2 instanceof Set) {
                str.getClass();
                bl7Var2.d(new bm8(str), (Set) value2);
            }
        }
        return new bl7(new LinkedHashMap(bl7Var2.a()), true);
    }
}
