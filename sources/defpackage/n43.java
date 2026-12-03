package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
public final class n43 implements ju4 {
    public final byte a;
    public final Object b;
    public final Object c;

    public n43(Object obj, Object obj2, byte b) {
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
        ffc ffcVar = ffc.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ((lu4) obj3).invoke(((yd9) obj2).a);
                return ffcVar;
            case 1:
                ((lu4) obj3).invoke(((yd9) obj2).a);
                return ffcVar;
            default:
                aea aeaVar = (aea) obj3;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                wld.a((l06) obj2, aeaVar);
                int f = aeaVar.f();
                for (int i = 0; i < f; i++) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj4 : aeaVar.h(i)) {
                        if (obj4 instanceof u06) {
                            arrayList.add(obj4);
                        }
                    }
                    if (arrayList.size() == 1) {
                        obj = arrayList.get(0);
                    } else {
                        obj = null;
                    }
                    u06 u06Var = (u06) obj;
                    if (u06Var != null && (names = u06Var.names()) != null) {
                        for (String str2 : names) {
                            if (ov5.a(aeaVar.e(), cea.c)) {
                                str = "enum value";
                            } else {
                                str = "property";
                            }
                            if (!linkedHashMap.containsKey(str2)) {
                                linkedHashMap.put(str2, Integer.valueOf(i));
                            } else {
                                throw new IllegalArgumentException("The suggested name '" + str2 + "' for " + str + ' ' + aeaVar.g(i) + " is already one of the names for " + str + ' ' + aeaVar.g(((Number) to6.a(linkedHashMap, str2)).intValue()) + " in " + aeaVar);
                            }
                        }
                        continue;
                    }
                }
                if (linkedHashMap.isEmpty()) {
                    return b54.a;
                }
                return linkedHashMap;
        }
    }
}
