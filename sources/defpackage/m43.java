package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
public final class m43 implements vw4 {
    public final byte a;
    public final Object b;
    public final Object c;

    public m43(Object obj, Object obj2, byte b) {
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
        a8f a8fVar = a8f.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ((xw4) obj3).invoke(((mi9) obj2).a);
                return a8fVar;
            case 1:
                ((xw4) obj3).invoke(((mi9) obj2).a);
                return a8fVar;
            default:
                oia oiaVar = (oia) obj3;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                sgg.a((n36) obj2, oiaVar);
                int f = oiaVar.f();
                for (int i = 0; i < f; i++) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj4 : oiaVar.h(i)) {
                        if (obj4 instanceof w36) {
                            arrayList.add(obj4);
                        }
                    }
                    if (arrayList.size() == 1) {
                        obj = arrayList.get(0);
                    } else {
                        obj = null;
                    }
                    w36 w36Var = (w36) obj;
                    if (w36Var != null && (names = w36Var.names()) != null) {
                        for (String str2 : names) {
                            if (vy5.a(oiaVar.e(), qia.c)) {
                                str = "enum value";
                            } else {
                                str = "property";
                            }
                            if (!linkedHashMap.containsKey(str2)) {
                                linkedHashMap.put(str2, Integer.valueOf(i));
                            } else {
                                throw new IllegalArgumentException("The suggested name '" + str2 + "' for " + str + ' ' + oiaVar.g(i) + " is already one of the names for " + str + ' ' + oiaVar.g(((Number) ws6.a(linkedHashMap, str2)).intValue()) + " in " + oiaVar);
                            }
                        }
                        continue;
                    }
                }
                if (linkedHashMap.isEmpty()) {
                    return e64.a;
                }
                return linkedHashMap;
        }
    }
}
