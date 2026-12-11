package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
public final class v43 implements bv4 {
    public final byte a;
    public final Object b;
    public final Object c;

    public v43(Object obj, Object obj2, byte b) {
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
        mhc mhcVar = mhc.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ((dv4) obj3).invoke(((jg9) obj2).a);
                return mhcVar;
            case 1:
                ((dv4) obj3).invoke(((jg9) obj2).a);
                return mhcVar;
            default:
                gga ggaVar = (gga) obj3;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                dod.a((e26) obj2, ggaVar);
                int f = ggaVar.f();
                for (int i = 0; i < f; i++) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj4 : ggaVar.h(i)) {
                        if (obj4 instanceof n26) {
                            arrayList.add(obj4);
                        }
                    }
                    if (arrayList.size() == 1) {
                        obj = arrayList.get(0);
                    } else {
                        obj = null;
                    }
                    n26 n26Var = (n26) obj;
                    if (n26Var != null && (names = n26Var.names()) != null) {
                        for (String str2 : names) {
                            if (fx5.a(ggaVar.e(), iga.c)) {
                                str = "enum value";
                            } else {
                                str = "property";
                            }
                            if (!linkedHashMap.containsKey(str2)) {
                                linkedHashMap.put(str2, Integer.valueOf(i));
                            } else {
                                throw new IllegalArgumentException("The suggested name '" + str2 + "' for " + str + ' ' + ggaVar.g(i) + " is already one of the names for " + str + ' ' + ggaVar.g(((Number) rq6.a(linkedHashMap, str2)).intValue()) + " in " + ggaVar);
                            }
                        }
                        continue;
                    }
                }
                if (linkedHashMap.isEmpty()) {
                    return i54.a;
                }
                return linkedHashMap;
        }
    }
}
