package defpackage;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
public abstract class u2f {
    public static HashMap a(ae1 ae1Var) {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        hashMap2.put("number", v2f.e((String) ae1Var.a));
        hashMap2.put("cvc", v2f.e((String) ae1Var.b));
        hashMap2.put("exp_month", (Integer) ae1Var.m);
        hashMap2.put("exp_year", (Integer) ae1Var.n);
        hashMap2.put("name", v2f.e((String) ae1Var.c));
        hashMap2.put("currency", v2f.e((String) ae1Var.l));
        hashMap2.put("address_line1", v2f.e((String) ae1Var.d));
        hashMap2.put("address_line2", v2f.e((String) ae1Var.e));
        hashMap2.put("address_city", v2f.e((String) ae1Var.f));
        hashMap2.put("address_zip", v2f.e((String) ae1Var.h));
        hashMap2.put("address_state", v2f.e((String) ae1Var.g));
        hashMap2.put("address_country", v2f.e((String) ae1Var.i));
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
