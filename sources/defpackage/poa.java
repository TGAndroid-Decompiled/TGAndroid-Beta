package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
public final class poa extends blb implements iu4 {
    public soa a;
    public dn7 b;

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        ?? blbVar = new blb(3, (dy2) obj3);
        blbVar.a = (soa) obj;
        blbVar.b = (dn7) obj2;
        return blbVar.invokeSuspend(lec.a);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        m3f.b(obj);
        soa soaVar = this.a;
        dn7 dn7Var = this.b;
        Set<qo8> keySet = dn7Var.a().keySet();
        ArrayList arrayList = new ArrayList(xm2.c(keySet, 10));
        for (qo8 qo8Var : keySet) {
            arrayList.add(qo8Var.a);
        }
        Map<String, ?> all = soaVar.a.getAll();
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
            LinkedHashSet linkedHashSet = soaVar.b;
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
        dn7 dn7Var2 = new dn7(new LinkedHashMap(dn7Var.a()), false);
        for (Map.Entry entry3 : linkedHashMap3.entrySet()) {
            String str = (String) entry3.getKey();
            Object value2 = entry3.getValue();
            if (value2 instanceof Boolean) {
                str.getClass();
                dn7Var2.d(new qo8(str), value2);
            } else if (value2 instanceof Float) {
                str.getClass();
                dn7Var2.d(new qo8(str), value2);
            } else if (value2 instanceof Integer) {
                str.getClass();
                dn7Var2.d(new qo8(str), value2);
            } else if (value2 instanceof Long) {
                str.getClass();
                dn7Var2.d(new qo8(str), value2);
            } else if (value2 instanceof String) {
                str.getClass();
                dn7Var2.d(new qo8(str), value2);
            } else if (value2 instanceof Set) {
                str.getClass();
                dn7Var2.d(new qo8(str), (Set) value2);
            }
        }
        return new dn7(new LinkedHashMap(dn7Var2.a()), true);
    }
}
