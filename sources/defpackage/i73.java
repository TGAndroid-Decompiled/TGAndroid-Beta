package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
public final class i73 implements u05 {
    public final byte a;
    public final Object b;
    public final Object c;

    public i73(Object obj, Object obj2, byte b) {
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
        rde rdeVar = rde.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ((w05) obj3).invoke(((zp9) obj2).a);
                return rdeVar;
            case 1:
                ((w05) obj3).invoke(((zp9) obj2).a);
                return rdeVar;
            default:
                xqa xqaVar = (xqa) obj3;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                qmf.a((j96) obj2, xqaVar);
                int f = xqaVar.f();
                for (int i = 0; i < f; i++) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj4 : xqaVar.h(i)) {
                        if (obj4 instanceof s96) {
                            arrayList.add(obj4);
                        }
                    }
                    if (arrayList.size() == 1) {
                        obj = arrayList.get(0);
                    } else {
                        obj = null;
                    }
                    s96 s96Var = (s96) obj;
                    if (s96Var != null && (names = s96Var.names()) != null) {
                        for (String str2 : names) {
                            if (i46.a(xqaVar.e(), zqa.c)) {
                                str = "enum value";
                            } else {
                                str = "property";
                            }
                            if (!linkedHashMap.containsKey(str2)) {
                                linkedHashMap.put(str2, Integer.valueOf(i));
                            } else {
                                throw new IllegalArgumentException("The suggested name '" + str2 + "' for " + str + ' ' + xqaVar.g(i) + " is already one of the names for " + str + ' ' + xqaVar.g(((Number) ny6.a(linkedHashMap, str2)).intValue()) + " in " + xqaVar);
                            }
                        }
                        continue;
                    }
                }
                if (linkedHashMap.isEmpty()) {
                    return t94.a;
                }
                return linkedHashMap;
        }
    }
}
