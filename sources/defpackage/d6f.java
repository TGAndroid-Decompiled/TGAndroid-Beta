package defpackage;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
public abstract class d6f {
    public static HashMap a(ae1 ae1Var) {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        hashMap2.put("number", g6f.e((String) ae1Var.a));
        hashMap2.put("cvc", g6f.e((String) ae1Var.b));
        hashMap2.put("exp_month", (Integer) ae1Var.m);
        hashMap2.put("exp_year", (Integer) ae1Var.n);
        hashMap2.put("name", g6f.e((String) ae1Var.c));
        hashMap2.put("currency", g6f.e((String) ae1Var.l));
        hashMap2.put("address_line1", g6f.e((String) ae1Var.d));
        hashMap2.put("address_line2", g6f.e((String) ae1Var.e));
        hashMap2.put("address_city", g6f.e((String) ae1Var.f));
        hashMap2.put("address_zip", g6f.e((String) ae1Var.h));
        hashMap2.put("address_state", g6f.e((String) ae1Var.g));
        hashMap2.put("address_country", g6f.e((String) ae1Var.i));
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
