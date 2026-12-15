package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
public final class j53 implements qv4 {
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
        mjc mjcVar = mjc.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ((sv4) obj3).invoke(((oh9) obj2).a);
                return mjcVar;
            case 1:
                ((sv4) obj3).invoke(((oh9) obj2).a);
                return mjcVar;
            default:
                oha ohaVar = (oha) obj3;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                fqd.a((c36) obj2, ohaVar);
                int f = ohaVar.f();
                for (int i = 0; i < f; i++) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj4 : ohaVar.h(i)) {
                        if (obj4 instanceof l36) {
                            arrayList.add(obj4);
                        }
                    }
                    if (arrayList.size() == 1) {
                        obj = arrayList.get(0);
                    } else {
                        obj = null;
                    }
                    l36 l36Var = (l36) obj;
                    if (l36Var != null && (names = l36Var.names()) != null) {
                        for (String str2 : names) {
                            if (dy5.a(ohaVar.e(), qha.c)) {
                                str = "enum value";
                            } else {
                                str = "property";
                            }
                            if (!linkedHashMap.containsKey(str2)) {
                                linkedHashMap.put(str2, Integer.valueOf(i));
                            } else {
                                throw new IllegalArgumentException("The suggested name '" + str2 + "' for " + str + ' ' + ohaVar.g(i) + " is already one of the names for " + str + ' ' + ohaVar.g(((Number) nr6.a(linkedHashMap, str2)).intValue()) + " in " + ohaVar);
                            }
                        }
                        continue;
                    }
                }
                if (linkedHashMap.isEmpty()) {
                    return y54.a;
                }
                return linkedHashMap;
        }
    }
}
