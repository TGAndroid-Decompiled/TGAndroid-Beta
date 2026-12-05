package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
public final class lqa extends hnb implements lv4 {
    public oqa a;
    public eo7 b;

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        ?? hnbVar = new hnb(3, (wy2) obj3);
        hnbVar.a = (oqa) obj;
        hnbVar.b = (eo7) obj2;
        return hnbVar.invokeSuspend(vgc.a);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        e6f.b(obj);
        oqa oqaVar = this.a;
        eo7 eo7Var = this.b;
        Set<oq8> keySet = eo7Var.a().keySet();
        ArrayList arrayList = new ArrayList(ln2.c(keySet, 10));
        for (oq8 oq8Var : keySet) {
            arrayList.add(oq8Var.a);
        }
        Map<String, ?> all = oqaVar.a.getAll();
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
            LinkedHashSet linkedHashSet = oqaVar.b;
            if (linkedHashSet != null) {
                z = linkedHashSet.contains(key);
            }
            if (z) {
                linkedHashMap.put(next.getKey(), next.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(fp6.b(linkedHashMap.size()));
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
        eo7 eo7Var2 = new eo7(new LinkedHashMap(eo7Var.a()), false);
        for (Map.Entry entry3 : linkedHashMap3.entrySet()) {
            String str = (String) entry3.getKey();
            Object value2 = entry3.getValue();
            if (value2 instanceof Boolean) {
                str.getClass();
                eo7Var2.d(new oq8(str), value2);
            } else if (value2 instanceof Float) {
                str.getClass();
                eo7Var2.d(new oq8(str), value2);
            } else if (value2 instanceof Integer) {
                str.getClass();
                eo7Var2.d(new oq8(str), value2);
            } else if (value2 instanceof Long) {
                str.getClass();
                eo7Var2.d(new oq8(str), value2);
            } else if (value2 instanceof String) {
                str.getClass();
                eo7Var2.d(new oq8(str), value2);
            } else if (value2 instanceof Set) {
                str.getClass();
                eo7Var2.d(new oq8(str), (Set) value2);
            }
        }
        return new eo7(new LinkedHashMap(eo7Var2.a()), true);
    }
}
