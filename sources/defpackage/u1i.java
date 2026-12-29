package defpackage;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
public abstract class u1i {
    public static HashMap a(qe1 qe1Var) {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        hashMap2.put("number", v1i.e((String) qe1Var.a));
        hashMap2.put("cvc", v1i.e((String) qe1Var.b));
        hashMap2.put("exp_month", (Integer) qe1Var.m);
        hashMap2.put("exp_year", (Integer) qe1Var.n);
        hashMap2.put("name", v1i.e((String) qe1Var.c));
        hashMap2.put("currency", v1i.e((String) qe1Var.l));
        hashMap2.put("address_line1", v1i.e((String) qe1Var.d));
        hashMap2.put("address_line2", v1i.e((String) qe1Var.e));
        hashMap2.put("address_city", v1i.e((String) qe1Var.f));
        hashMap2.put("address_zip", v1i.e((String) qe1Var.h));
        hashMap2.put("address_state", v1i.e((String) qe1Var.g));
        hashMap2.put("address_country", v1i.e((String) qe1Var.i));
        Iterator it = new HashSet(hashMap2.keySet()).iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (hashMap2.get(str) == null) {
                hashMap2.remove(str);
            }
        }
        hashMap.put("card", hashMap2);
        return hashMap;
    }
}
