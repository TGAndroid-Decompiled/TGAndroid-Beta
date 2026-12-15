package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
public final class j53 implements tv4 {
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
        qjc qjcVar = qjc.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ((vv4) obj3).invoke(((rh9) obj2).a);
                return qjcVar;
            case 1:
                ((vv4) obj3).invoke(((rh9) obj2).a);
                return qjcVar;
            default:
                rha rhaVar = (rha) obj3;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                jqd.a((f36) obj2, rhaVar);
                int f = rhaVar.f();
                for (int i = 0; i < f; i++) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj4 : rhaVar.h(i)) {
                        if (obj4 instanceof o36) {
                            arrayList.add(obj4);
                        }
                    }
                    if (arrayList.size() == 1) {
                        obj = arrayList.get(0);
                    } else {
                        obj = null;
                    }
                    o36 o36Var = (o36) obj;
                    if (o36Var != null && (names = o36Var.names()) != null) {
                        for (String str2 : names) {
                            if (gy5.a(rhaVar.e(), tha.c)) {
                                str = "enum value";
                            } else {
                                str = "property";
                            }
                            if (!linkedHashMap.containsKey(str2)) {
                                linkedHashMap.put(str2, Integer.valueOf(i));
                            } else {
                                throw new IllegalArgumentException("The suggested name '" + str2 + "' for " + str + ' ' + rhaVar.g(i) + " is already one of the names for " + str + ' ' + rhaVar.g(((Number) qr6.a(linkedHashMap, str2)).intValue()) + " in " + rhaVar);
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
