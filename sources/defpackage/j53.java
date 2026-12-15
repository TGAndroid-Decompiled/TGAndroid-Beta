package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
public final class j53 implements rv4 {
    public final byte a;
    public final Object b;
    public final Object c;

    public j53(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final Object invoke() {
        Object obj;
        String[] names;
        String str;
        byte b = this.a;
        ojc ojcVar = ojc.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ((tv4) obj3).invoke(((ph9) obj2).a);
                return ojcVar;
            case 1:
                ((tv4) obj3).invoke(((ph9) obj2).a);
                return ojcVar;
            default:
                pha phaVar = (pha) obj3;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                hqd.a((d36) obj2, phaVar);
                int f = phaVar.f();
                for (int i = 0; i < f; i++) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj4 : phaVar.h(i)) {
                        if (obj4 instanceof m36) {
                            arrayList.add(obj4);
                        }
                    }
                    if (arrayList.size() == 1) {
                        obj = arrayList.get(0);
                    } else {
                        obj = null;
                    }
                    m36 m36Var = (m36) obj;
                    if (m36Var != null && (names = m36Var.names()) != null) {
                        for (String str2 : names) {
                            if (ey5.a(phaVar.e(), rha.c)) {
                                str = "enum value";
                            } else {
                                str = "property";
                            }
                            if (!linkedHashMap.containsKey(str2)) {
                                linkedHashMap.put(str2, Integer.valueOf(i));
                            } else {
                                throw new IllegalArgumentException("The suggested name '" + str2 + "' for " + str + ' ' + phaVar.g(i) + " is already one of the names for " + str + ' ' + phaVar.g(((Number) or6.a(linkedHashMap, str2)).intValue()) + " in " + phaVar);
                            }
                        }
                        continue;
                    }
                }
                if (linkedHashMap.isEmpty()) {
                    return z54.a;
                }
                return linkedHashMap;
        }
    }
}
