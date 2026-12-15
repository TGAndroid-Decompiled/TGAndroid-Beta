package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
public final class j53 implements ov4 {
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
        fjc fjcVar = fjc.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ((qv4) obj3).invoke(((lh9) obj2).a);
                return fjcVar;
            case 1:
                ((qv4) obj3).invoke(((lh9) obj2).a);
                return fjcVar;
            default:
                lha lhaVar = (lha) obj3;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                vpd.a((a36) obj2, lhaVar);
                int f = lhaVar.f();
                for (int i = 0; i < f; i++) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj4 : lhaVar.h(i)) {
                        if (obj4 instanceof j36) {
                            arrayList.add(obj4);
                        }
                    }
                    if (arrayList.size() == 1) {
                        obj = arrayList.get(0);
                    } else {
                        obj = null;
                    }
                    j36 j36Var = (j36) obj;
                    if (j36Var != null && (names = j36Var.names()) != null) {
                        for (String str2 : names) {
                            if (by5.a(lhaVar.e(), nha.c)) {
                                str = "enum value";
                            } else {
                                str = "property";
                            }
                            if (!linkedHashMap.containsKey(str2)) {
                                linkedHashMap.put(str2, Integer.valueOf(i));
                            } else {
                                throw new IllegalArgumentException("The suggested name '" + str2 + "' for " + str + ' ' + lhaVar.g(i) + " is already one of the names for " + str + ' ' + lhaVar.g(((Number) lr6.a(linkedHashMap, str2)).intValue()) + " in " + lhaVar);
                            }
                        }
                        continue;
                    }
                }
                if (linkedHashMap.isEmpty()) {
                    return w54.a;
                }
                return linkedHashMap;
        }
    }
}
