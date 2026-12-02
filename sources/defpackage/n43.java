package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
public final class n43 implements ku4 {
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
        gfc gfcVar = gfc.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ((mu4) obj3).invoke(((zd9) obj2).a);
                return gfcVar;
            case 1:
                ((mu4) obj3).invoke(((zd9) obj2).a);
                return gfcVar;
            default:
                bea beaVar = (bea) obj3;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                xld.a((m06) obj2, beaVar);
                int f = beaVar.f();
                for (int i = 0; i < f; i++) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj4 : beaVar.h(i)) {
                        if (obj4 instanceof v06) {
                            arrayList.add(obj4);
                        }
                    }
                    if (arrayList.size() == 1) {
                        obj = arrayList.get(0);
                    } else {
                        obj = null;
                    }
                    v06 v06Var = (v06) obj;
                    if (v06Var != null && (names = v06Var.names()) != null) {
                        for (String str2 : names) {
                            if (pv5.a(beaVar.e(), dea.c)) {
                                str = "enum value";
                            } else {
                                str = "property";
                            }
                            if (!linkedHashMap.containsKey(str2)) {
                                linkedHashMap.put(str2, Integer.valueOf(i));
                            } else {
                                throw new IllegalArgumentException("The suggested name '" + str2 + "' for " + str + ' ' + beaVar.g(i) + " is already one of the names for " + str + ' ' + beaVar.g(((Number) uo6.a(linkedHashMap, str2)).intValue()) + " in " + beaVar);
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
