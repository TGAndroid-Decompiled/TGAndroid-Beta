package defpackage;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
public abstract class i2f {
    public static HashMap a(bd1 bd1Var) {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        hashMap2.put("number", j2f.e((String) bd1Var.a));
        hashMap2.put("cvc", j2f.e((String) bd1Var.b));
        hashMap2.put("exp_month", (Integer) bd1Var.m);
        hashMap2.put("exp_year", (Integer) bd1Var.n);
        hashMap2.put("name", j2f.e((String) bd1Var.c));
        hashMap2.put("currency", j2f.e((String) bd1Var.l));
        hashMap2.put("address_line1", j2f.e((String) bd1Var.d));
        hashMap2.put("address_line2", j2f.e((String) bd1Var.e));
        hashMap2.put("address_city", j2f.e((String) bd1Var.f));
        hashMap2.put("address_zip", j2f.e((String) bd1Var.h));
        hashMap2.put("address_state", j2f.e((String) bd1Var.g));
        hashMap2.put("address_country", j2f.e((String) bd1Var.i));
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
