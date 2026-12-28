package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
public final class l43 implements uw4 {
    public final byte a;
    public final Object b;
    public final Object c;

    public l43(Object obj, Object obj2, byte b) {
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
        j4f j4fVar = j4f.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ((ww4) obj3).invoke(((ug9) obj2).a);
                return j4fVar;
            case 1:
                ((ww4) obj3).invoke(((ug9) obj2).a);
                return j4fVar;
            default:
                uga ugaVar = (uga) obj3;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                zcg.a((m36) obj2, ugaVar);
                int f = ugaVar.f();
                for (int i = 0; i < f; i++) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj4 : ugaVar.h(i)) {
                        if (obj4 instanceof v36) {
                            arrayList.add(obj4);
                        }
                    }
                    if (arrayList.size() == 1) {
                        obj = arrayList.get(0);
                    } else {
                        obj = null;
                    }
                    v36 v36Var = (v36) obj;
                    if (v36Var != null && (names = v36Var.names()) != null) {
                        for (String str2 : names) {
                            if (uy5.a(ugaVar.e(), wga.c)) {
                                str = "enum value";
                            } else {
                                str = "property";
                            }
                            if (!linkedHashMap.containsKey(str2)) {
                                linkedHashMap.put(str2, Integer.valueOf(i));
                            } else {
                                throw new IllegalArgumentException("The suggested name '" + str2 + "' for " + str + ' ' + ugaVar.g(i) + " is already one of the names for " + str + ' ' + ugaVar.g(((Number) pr6.a(linkedHashMap, str2)).intValue()) + " in " + ugaVar);
                            }
                        }
                        continue;
                    }
                }
                if (linkedHashMap.isEmpty()) {
                    return d64.a;
                }
                return linkedHashMap;
        }
    }
}
