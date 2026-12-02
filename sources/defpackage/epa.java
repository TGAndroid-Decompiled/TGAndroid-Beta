package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
public final class epa extends ulb implements cv4 {
    public hpa a;
    public tn7 b;

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        ?? ulbVar = new ulb(3, (wy2) obj3);
        ulbVar.a = (hpa) obj;
        ulbVar.b = (tn7) obj2;
        return ulbVar.invokeSuspend(gfc.a);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        k4f.b(obj);
        hpa hpaVar = this.a;
        tn7 tn7Var = this.b;
        Set<fp8> keySet = tn7Var.a().keySet();
        ArrayList arrayList = new ArrayList(ln2.c(keySet, 10));
        for (fp8 fp8Var : keySet) {
            arrayList.add(fp8Var.a);
        }
        Map<String, ?> all = hpaVar.a.getAll();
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
            LinkedHashSet linkedHashSet = hpaVar.b;
            if (linkedHashSet != null) {
                z = linkedHashSet.contains(key);
            }
            if (z) {
                linkedHashMap.put(next.getKey(), next.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(uo6.b(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key2 = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Set) {
                value = jn2.m((Iterable) value);
            }
            linkedHashMap2.put(key2, value);
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            if (!arrayList.contains((String) entry2.getKey())) {
                linkedHashMap3.put(entry2.getKey(), entry2.getValue());
            }
        }
        tn7 tn7Var2 = new tn7(new LinkedHashMap(tn7Var.a()), false);
        for (Map.Entry entry3 : linkedHashMap3.entrySet()) {
            String str = (String) entry3.getKey();
            Object value2 = entry3.getValue();
            if (value2 instanceof Boolean) {
                str.getClass();
                tn7Var2.d(new fp8(str), value2);
            } else if (value2 instanceof Float) {
                str.getClass();
                tn7Var2.d(new fp8(str), value2);
            } else if (value2 instanceof Integer) {
                str.getClass();
                tn7Var2.d(new fp8(str), value2);
            } else if (value2 instanceof Long) {
                str.getClass();
                tn7Var2.d(new fp8(str), value2);
            } else if (value2 instanceof String) {
                str.getClass();
                tn7Var2.d(new fp8(str), value2);
            } else if (value2 instanceof Set) {
                str.getClass();
                tn7Var2.d(new fp8(str), (Set) value2);
            }
        }
        return new tn7(new LinkedHashMap(tn7Var2.a()), true);
    }
}
