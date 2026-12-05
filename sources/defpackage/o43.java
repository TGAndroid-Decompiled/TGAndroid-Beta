package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
public final class o43 implements tu4 {
    public final byte a;
    public final Object b;
    public final Object c;

    public o43(Object obj, Object obj2, byte b) {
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
        vgc vgcVar = vgc.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ((vu4) obj3).invoke(((ef9) obj2).a);
                return vgcVar;
            case 1:
                ((vu4) obj3).invoke(((ef9) obj2).a);
                return vgcVar;
            default:
                ifa ifaVar = (ifa) obj3;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                mnd.a((w06) obj2, ifaVar);
                int f = ifaVar.f();
                for (int i = 0; i < f; i++) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj4 : ifaVar.h(i)) {
                        if (obj4 instanceof f16) {
                            arrayList.add(obj4);
                        }
                    }
                    if (arrayList.size() == 1) {
                        obj = arrayList.get(0);
                    } else {
                        obj = null;
                    }
                    f16 f16Var = (f16) obj;
                    if (f16Var != null && (names = f16Var.names()) != null) {
                        for (String str2 : names) {
                            if (yv5.a(ifaVar.e(), kfa.c)) {
                                str = "enum value";
                            } else {
                                str = "property";
                            }
                            if (!linkedHashMap.containsKey(str2)) {
                                linkedHashMap.put(str2, Integer.valueOf(i));
                            } else {
                                throw new IllegalArgumentException("The suggested name '" + str2 + "' for " + str + ' ' + ifaVar.g(i) + " is already one of the names for " + str + ' ' + ifaVar.g(((Number) fp6.a(linkedHashMap, str2)).intValue()) + " in " + ifaVar);
                            }
                        }
                        continue;
                    }
                }
                if (linkedHashMap.isEmpty()) {
                    return c54.a;
                }
                return linkedHashMap;
        }
    }
}
