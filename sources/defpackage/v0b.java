package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
public final class v0b extends gyb implements n05 {
    public y0b a;
    public fw7 b;

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        ?? gybVar = new gyb(3, (v03) obj3);
        gybVar.a = (y0b) obj;
        gybVar.b = (fw7) obj2;
        return gybVar.invokeSuspend(fsc.a);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        wjf.b(obj);
        y0b y0bVar = this.a;
        fw7 fw7Var = this.b;
        Set<nz8> keySet = fw7Var.a().keySet();
        ArrayList arrayList = new ArrayList(jp2.c(keySet, 10));
        for (nz8 nz8Var : keySet) {
            arrayList.add(nz8Var.a);
        }
        Map<String, ?> all = y0bVar.a.getAll();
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
            LinkedHashSet linkedHashSet = y0bVar.b;
            if (linkedHashSet != null) {
                z = linkedHashSet.contains(key);
            }
            if (z) {
                linkedHashMap.put(next.getKey(), next.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(kx6.b(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key2 = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Set) {
                value = hp2.m((Iterable) value);
            }
            linkedHashMap2.put(key2, value);
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            if (!arrayList.contains((String) entry2.getKey())) {
                linkedHashMap3.put(entry2.getKey(), entry2.getValue());
            }
        }
        fw7 fw7Var2 = new fw7(new LinkedHashMap(fw7Var.a()), false);
        for (Map.Entry entry3 : linkedHashMap3.entrySet()) {
            String str = (String) entry3.getKey();
            Object value2 = entry3.getValue();
            if (value2 instanceof Boolean) {
                str.getClass();
                fw7Var2.d(new nz8(str), value2);
            } else if (value2 instanceof Float) {
                str.getClass();
                fw7Var2.d(new nz8(str), value2);
            } else if (value2 instanceof Integer) {
                str.getClass();
                fw7Var2.d(new nz8(str), value2);
            } else if (value2 instanceof Long) {
                str.getClass();
                fw7Var2.d(new nz8(str), value2);
            } else if (value2 instanceof String) {
                str.getClass();
                fw7Var2.d(new nz8(str), value2);
            } else if (value2 instanceof Set) {
                str.getClass();
                fw7Var2.d(new nz8(str), (Set) value2);
            }
        }
        return new fw7(new LinkedHashMap(fw7Var2.a()), true);
    }
}
