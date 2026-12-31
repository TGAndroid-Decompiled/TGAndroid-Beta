package defpackage;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
public abstract class vai {
    public static HashMap a(be1 be1Var) {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        hashMap2.put("number", yai.e((String) be1Var.a));
        hashMap2.put("cvc", yai.e((String) be1Var.b));
        hashMap2.put("exp_month", (Integer) be1Var.m);
        hashMap2.put("exp_year", (Integer) be1Var.n);
        hashMap2.put("name", yai.e((String) be1Var.c));
        hashMap2.put("currency", yai.e((String) be1Var.l));
        hashMap2.put("address_line1", yai.e((String) be1Var.d));
        hashMap2.put("address_line2", yai.e((String) be1Var.e));
        hashMap2.put("address_city", yai.e((String) be1Var.f));
        hashMap2.put("address_zip", yai.e((String) be1Var.h));
        hashMap2.put("address_state", yai.e((String) be1Var.g));
        hashMap2.put("address_country", yai.e((String) be1Var.i));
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
