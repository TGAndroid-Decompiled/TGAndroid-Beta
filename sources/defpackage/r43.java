package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
public final class r43 implements yu4 {
    public final byte a;
    public final Object b;
    public final Object c;

    public r43(Object obj, Object obj2, byte b) {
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
        chc chcVar = chc.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ((av4) obj3).invoke(((of9) obj2).a);
                return chcVar;
            case 1:
                ((av4) obj3).invoke(((of9) obj2).a);
                return chcVar;
            default:
                tfa tfaVar = (tfa) obj3;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                rnd.a((b16) obj2, tfaVar);
                int f = tfaVar.f();
                for (int i = 0; i < f; i++) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj4 : tfaVar.h(i)) {
                        if (obj4 instanceof k16) {
                            arrayList.add(obj4);
                        }
                    }
                    if (arrayList.size() == 1) {
                        obj = arrayList.get(0);
                    } else {
                        obj = null;
                    }
                    k16 k16Var = (k16) obj;
                    if (k16Var != null && (names = k16Var.names()) != null) {
                        for (String str2 : names) {
                            if (dw5.a(tfaVar.e(), vfa.c)) {
                                str = "enum value";
                            } else {
                                str = "property";
                            }
                            if (!linkedHashMap.containsKey(str2)) {
                                linkedHashMap.put(str2, Integer.valueOf(i));
                            } else {
                                throw new IllegalArgumentException("The suggested name '" + str2 + "' for " + str + ' ' + tfaVar.g(i) + " is already one of the names for " + str + ' ' + tfaVar.g(((Number) lp6.a(linkedHashMap, str2)).intValue()) + " in " + tfaVar);
                            }
                        }
                        continue;
                    }
                }
                if (linkedHashMap.isEmpty()) {
                    return g54.a;
                }
                return linkedHashMap;
        }
    }
}
