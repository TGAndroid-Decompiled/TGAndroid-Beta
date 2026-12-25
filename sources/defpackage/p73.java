package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
public final class p73 implements y05 {
    public final byte a;
    public final Object b;
    public final Object c;

    public p73(Object obj, Object obj2, byte b) {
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
        etc etcVar = etc.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ((a15) obj3).invoke(((fp9) obj2).a);
                return etcVar;
            case 1:
                ((a15) obj3).invoke(((fp9) obj2).a);
                return etcVar;
            default:
                fqa fqaVar = (fqa) obj3;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                a2e.a((o96) obj2, fqaVar);
                int f = fqaVar.f();
                for (int i = 0; i < f; i++) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj4 : fqaVar.h(i)) {
                        if (obj4 instanceof x96) {
                            arrayList.add(obj4);
                        }
                    }
                    if (arrayList.size() == 1) {
                        obj = arrayList.get(0);
                    } else {
                        obj = null;
                    }
                    x96 x96Var = (x96) obj;
                    if (x96Var != null && (names = x96Var.names()) != null) {
                        for (String str2 : names) {
                            if (n46.a(fqaVar.e(), hqa.c)) {
                                str = "enum value";
                            } else {
                                str = "property";
                            }
                            if (!linkedHashMap.containsKey(str2)) {
                                linkedHashMap.put(str2, Integer.valueOf(i));
                            } else {
                                throw new IllegalArgumentException("The suggested name '" + str2 + "' for " + str + ' ' + fqaVar.g(i) + " is already one of the names for " + str + ' ' + fqaVar.g(((Number) fy6.a(linkedHashMap, str2)).intValue()) + " in " + fqaVar);
                            }
                        }
                        continue;
                    }
                }
                if (linkedHashMap.isEmpty()) {
                    return x94.a;
                }
                return linkedHashMap;
        }
    }
}
