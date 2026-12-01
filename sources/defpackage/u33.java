package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
public final class u33 implements qt4 {
    public final byte a;
    public final Object b;
    public final Object c;

    public u33(Object obj, Object obj2, byte b) {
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
        gec gecVar = gec.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ((st4) obj3).invoke(((fd9) obj2).a);
                return gecVar;
            case 1:
                ((st4) obj3).invoke(((fd9) obj2).a);
                return gecVar;
            default:
                ida idaVar = (ida) obj3;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                tkd.a((rz5) obj2, idaVar);
                int f = idaVar.f();
                for (int i = 0; i < f; i++) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj4 : idaVar.h(i)) {
                        if (obj4 instanceof a06) {
                            arrayList.add(obj4);
                        }
                    }
                    if (arrayList.size() == 1) {
                        obj = arrayList.get(0);
                    } else {
                        obj = null;
                    }
                    a06 a06Var = (a06) obj;
                    if (a06Var != null && (names = a06Var.names()) != null) {
                        for (String str2 : names) {
                            if (uu5.a(idaVar.e(), kda.c)) {
                                str = "enum value";
                            } else {
                                str = "property";
                            }
                            if (!linkedHashMap.containsKey(str2)) {
                                linkedHashMap.put(str2, Integer.valueOf(i));
                            } else {
                                throw new IllegalArgumentException("The suggested name '" + str2 + "' for " + str + ' ' + idaVar.g(i) + " is already one of the names for " + str + ' ' + idaVar.g(((Number) ao6.a(linkedHashMap, str2)).intValue()) + " in " + idaVar);
                            }
                        }
                        continue;
                    }
                }
                if (linkedHashMap.isEmpty()) {
                    return g44.a;
                }
                return linkedHashMap;
        }
    }
}
