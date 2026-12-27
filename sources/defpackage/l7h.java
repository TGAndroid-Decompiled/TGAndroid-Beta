package defpackage;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
public abstract class l7h {
    public static HashMap a(yf1 yf1Var) {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        hashMap2.put("number", o7h.e((String) yf1Var.a));
        hashMap2.put("cvc", o7h.e((String) yf1Var.b));
        hashMap2.put("exp_month", (Integer) yf1Var.m);
        hashMap2.put("exp_year", (Integer) yf1Var.n);
        hashMap2.put("name", o7h.e((String) yf1Var.c));
        hashMap2.put("currency", o7h.e((String) yf1Var.l));
        hashMap2.put("address_line1", o7h.e((String) yf1Var.d));
        hashMap2.put("address_line2", o7h.e((String) yf1Var.e));
        hashMap2.put("address_city", o7h.e((String) yf1Var.f));
        hashMap2.put("address_zip", o7h.e((String) yf1Var.h));
        hashMap2.put("address_state", o7h.e((String) yf1Var.g));
        hashMap2.put("address_country", o7h.e((String) yf1Var.i));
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
