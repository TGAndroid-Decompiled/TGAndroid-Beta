package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
public final class tua extends lsb implements qw4 {
    public wua a;
    public ir7 b;

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        ?? lsbVar = new lsb(3, (nz2) obj3);
        lsbVar.a = (wua) obj;
        lsbVar.b = (ir7) obj2;
        return lsbVar.invokeSuspend(emc.a);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        jcf.b(obj);
        wua wuaVar = this.a;
        ir7 ir7Var = this.b;
        Set<mu8> keySet = ir7Var.a().keySet();
        ArrayList arrayList = new ArrayList(eo2.c(keySet, 10));
        for (mu8 mu8Var : keySet) {
            arrayList.add(mu8Var.a);
        }
        Map<String, ?> all = wuaVar.a.getAll();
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
            LinkedHashSet linkedHashSet = wuaVar.b;
            if (linkedHashSet != null) {
                z = linkedHashSet.contains(key);
            }
            if (z) {
                linkedHashMap.put(next.getKey(), next.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(ss6.b(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key2 = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Set) {
                value = co2.m((Iterable) value);
            }
            linkedHashMap2.put(key2, value);
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            if (!arrayList.contains((String) entry2.getKey())) {
                linkedHashMap3.put(entry2.getKey(), entry2.getValue());
            }
        }
        ir7 ir7Var2 = new ir7(new LinkedHashMap(ir7Var.a()), false);
        for (Map.Entry entry3 : linkedHashMap3.entrySet()) {
            String str = (String) entry3.getKey();
            Object value2 = entry3.getValue();
            if (value2 instanceof Boolean) {
                str.getClass();
                ir7Var2.d(new mu8(str), value2);
            } else if (value2 instanceof Float) {
                str.getClass();
                ir7Var2.d(new mu8(str), value2);
            } else if (value2 instanceof Integer) {
                str.getClass();
                ir7Var2.d(new mu8(str), value2);
            } else if (value2 instanceof Long) {
                str.getClass();
                ir7Var2.d(new mu8(str), value2);
            } else if (value2 instanceof String) {
                str.getClass();
                ir7Var2.d(new mu8(str), value2);
            } else if (value2 instanceof Set) {
                str.getClass();
                ir7Var2.d(new mu8(str), (Set) value2);
            }
        }
        return new ir7(new LinkedHashMap(ir7Var2.a()), true);
    }
}
