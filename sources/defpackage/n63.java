package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
public final class n63 implements vz4 {
    public final byte a;
    public final Object b;
    public final Object c;

    public n63(Object obj, Object obj2, byte b) {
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
        fsc fscVar = fsc.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ((xz4) obj3).invoke(((mo9) obj2).a);
                return fscVar;
            case 1:
                ((xz4) obj3).invoke(((mo9) obj2).a);
                return fscVar;
            default:
                opa opaVar = (opa) obj3;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                r0e.a((j86) obj2, opaVar);
                int f = opaVar.f();
                for (int i = 0; i < f; i++) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj4 : opaVar.h(i)) {
                        if (obj4 instanceof s86) {
                            arrayList.add(obj4);
                        }
                    }
                    if (arrayList.size() == 1) {
                        obj = arrayList.get(0);
                    } else {
                        obj = null;
                    }
                    s86 s86Var = (s86) obj;
                    if (s86Var != null && (names = s86Var.names()) != null) {
                        for (String str2 : names) {
                            if (j36.a(opaVar.e(), qpa.c)) {
                                str = "enum value";
                            } else {
                                str = "property";
                            }
                            if (!linkedHashMap.containsKey(str2)) {
                                linkedHashMap.put(str2, Integer.valueOf(i));
                            } else {
                                throw new IllegalArgumentException("The suggested name '" + str2 + "' for " + str + ' ' + opaVar.g(i) + " is already one of the names for " + str + ' ' + opaVar.g(((Number) kx6.a(linkedHashMap, str2)).intValue()) + " in " + opaVar);
                            }
                        }
                        continue;
                    }
                }
                if (linkedHashMap.isEmpty()) {
                    return s84.a;
                }
                return linkedHashMap;
        }
    }
}
