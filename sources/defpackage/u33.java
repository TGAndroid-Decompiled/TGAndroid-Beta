package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
public final class u33 implements rt4 {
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
        jec jecVar = jec.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ((tt4) obj3).invoke(((id9) obj2).a);
                return jecVar;
            case 1:
                ((tt4) obj3).invoke(((id9) obj2).a);
                return jecVar;
            default:
                lda ldaVar = (lda) obj3;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                wkd.a((sz5) obj2, ldaVar);
                int f = ldaVar.f();
                for (int i = 0; i < f; i++) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj4 : ldaVar.h(i)) {
                        if (obj4 instanceof b06) {
                            arrayList.add(obj4);
                        }
                    }
                    if (arrayList.size() == 1) {
                        obj = arrayList.get(0);
                    } else {
                        obj = null;
                    }
                    b06 b06Var = (b06) obj;
                    if (b06Var != null && (names = b06Var.names()) != null) {
                        for (String str2 : names) {
                            if (vu5.a(ldaVar.e(), nda.c)) {
                                str = "enum value";
                            } else {
                                str = "property";
                            }
                            if (!linkedHashMap.containsKey(str2)) {
                                linkedHashMap.put(str2, Integer.valueOf(i));
                            } else {
                                throw new IllegalArgumentException("The suggested name '" + str2 + "' for " + str + ' ' + ldaVar.g(i) + " is already one of the names for " + str + ' ' + ldaVar.g(((Number) bo6.a(linkedHashMap, str2)).intValue()) + " in " + ldaVar);
                            }
                        }
                        continue;
                    }
                }
                if (linkedHashMap.isEmpty()) {
                    return h44.a;
                }
                return linkedHashMap;
        }
    }
}
