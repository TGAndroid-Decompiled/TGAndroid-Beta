package defpackage;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
public abstract class b4f {
    public static HashMap a(bd1 bd1Var) {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        hashMap2.put("number", c4f.e((String) bd1Var.a));
        hashMap2.put("cvc", c4f.e((String) bd1Var.b));
        hashMap2.put("exp_month", (Integer) bd1Var.m);
        hashMap2.put("exp_year", (Integer) bd1Var.n);
        hashMap2.put("name", c4f.e((String) bd1Var.c));
        hashMap2.put("currency", c4f.e((String) bd1Var.l));
        hashMap2.put("address_line1", c4f.e((String) bd1Var.d));
        hashMap2.put("address_line2", c4f.e((String) bd1Var.e));
        hashMap2.put("address_city", c4f.e((String) bd1Var.f));
        hashMap2.put("address_zip", c4f.e((String) bd1Var.h));
        hashMap2.put("address_state", c4f.e((String) bd1Var.g));
        hashMap2.put("address_country", c4f.e((String) bd1Var.i));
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
