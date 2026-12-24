package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
public final class f53 implements yv4 {
    public final byte a;
    public final Object b;
    public final Object c;

    public f53(Object obj, Object obj2, byte b) {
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
        emc emcVar = emc.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ((aw4) obj3).invoke(((mj9) obj2).a);
                return emcVar;
            case 1:
                ((aw4) obj3).invoke(((mj9) obj2).a);
                return emcVar;
            default:
                nja njaVar = (nja) obj3;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                qtd.a((q36) obj2, njaVar);
                int f = njaVar.f();
                for (int i = 0; i < f; i++) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj4 : njaVar.h(i)) {
                        if (obj4 instanceof z36) {
                            arrayList.add(obj4);
                        }
                    }
                    if (arrayList.size() == 1) {
                        obj = arrayList.get(0);
                    } else {
                        obj = null;
                    }
                    z36 z36Var = (z36) obj;
                    if (z36Var != null && (names = z36Var.names()) != null) {
                        for (String str2 : names) {
                            if (ry5.a(njaVar.e(), pja.c)) {
                                str = "enum value";
                            } else {
                                str = "property";
                            }
                            if (!linkedHashMap.containsKey(str2)) {
                                linkedHashMap.put(str2, Integer.valueOf(i));
                            } else {
                                throw new IllegalArgumentException("The suggested name '" + str2 + "' for " + str + ' ' + njaVar.g(i) + " is already one of the names for " + str + ' ' + njaVar.g(((Number) ss6.a(linkedHashMap, str2)).intValue()) + " in " + njaVar);
                            }
                        }
                        continue;
                    }
                }
                if (linkedHashMap.isEmpty()) {
                    return x54.a;
                }
                return linkedHashMap;
        }
    }
}
