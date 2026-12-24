package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
public final class r73 implements a15 {
    public final byte a;
    public final Object b;
    public final Object c;

    public r73(Object obj, Object obj2, byte b) {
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
        nuc nucVar = nuc.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ((c15) obj3).invoke(((fq9) obj2).a);
                return nucVar;
            case 1:
                ((c15) obj3).invoke(((fq9) obj2).a);
                return nucVar;
            default:
                fra fraVar = (fra) obj3;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                f3e.a((r96) obj2, fraVar);
                int f = fraVar.f();
                for (int i = 0; i < f; i++) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj4 : fraVar.h(i)) {
                        if (obj4 instanceof aa6) {
                            arrayList.add(obj4);
                        }
                    }
                    if (arrayList.size() == 1) {
                        obj = arrayList.get(0);
                    } else {
                        obj = null;
                    }
                    aa6 aa6Var = (aa6) obj;
                    if (aa6Var != null && (names = aa6Var.names()) != null) {
                        for (String str2 : names) {
                            if (q46.a(fraVar.e(), hra.c)) {
                                str = "enum value";
                            } else {
                                str = "property";
                            }
                            if (!linkedHashMap.containsKey(str2)) {
                                linkedHashMap.put(str2, Integer.valueOf(i));
                            } else {
                                throw new IllegalArgumentException("The suggested name '" + str2 + "' for " + str + ' ' + fraVar.g(i) + " is already one of the names for " + str + ' ' + fraVar.g(((Number) uy6.a(linkedHashMap, str2)).intValue()) + " in " + fraVar);
                            }
                        }
                        continue;
                    }
                }
                if (linkedHashMap.isEmpty()) {
                    return z94.a;
                }
                return linkedHashMap;
        }
    }
}
