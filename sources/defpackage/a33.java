package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
public final class a33 implements us4 {
    public final byte a;
    public final Object b;
    public final Object c;

    public a33(Object obj, Object obj2, byte b) {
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
        edc edcVar = edc.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ((ws4) obj3).invoke(((ec9) obj2).a);
                return edcVar;
            case 1:
                ((ws4) obj3).invoke(((ec9) obj2).a);
                return edcVar;
            default:
                hca hcaVar = (hca) obj3;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                tjd.a((uy5) obj2, hcaVar);
                int f = hcaVar.f();
                for (int i = 0; i < f; i++) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj4 : hcaVar.h(i)) {
                        if (obj4 instanceof dz5) {
                            arrayList.add(obj4);
                        }
                    }
                    if (arrayList.size() == 1) {
                        obj = arrayList.get(0);
                    } else {
                        obj = null;
                    }
                    dz5 dz5Var = (dz5) obj;
                    if (dz5Var != null && (names = dz5Var.names()) != null) {
                        for (String str2 : names) {
                            if (xt5.a(hcaVar.e(), jca.c)) {
                                str = "enum value";
                            } else {
                                str = "property";
                            }
                            if (!linkedHashMap.containsKey(str2)) {
                                linkedHashMap.put(str2, Integer.valueOf(i));
                            } else {
                                throw new IllegalArgumentException("The suggested name '" + str2 + "' for " + str + ' ' + hcaVar.g(i) + " is already one of the names for " + str + ' ' + hcaVar.g(((Number) dn6.a(linkedHashMap, str2)).intValue()) + " in " + hcaVar);
                            }
                        }
                        continue;
                    }
                }
                if (linkedHashMap.isEmpty()) {
                    return k34.a;
                }
                return linkedHashMap;
        }
    }
}
