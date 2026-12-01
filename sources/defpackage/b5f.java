package defpackage;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
public abstract class b5f {
    public static HashMap a(nd1 nd1Var) {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        hashMap2.put("number", e5f.e((String) nd1Var.a));
        hashMap2.put("cvc", e5f.e((String) nd1Var.b));
        hashMap2.put("exp_month", (Integer) nd1Var.m);
        hashMap2.put("exp_year", (Integer) nd1Var.n);
        hashMap2.put("name", e5f.e((String) nd1Var.c));
        hashMap2.put("currency", e5f.e((String) nd1Var.l));
        hashMap2.put("address_line1", e5f.e((String) nd1Var.d));
        hashMap2.put("address_line2", e5f.e((String) nd1Var.e));
        hashMap2.put("address_city", e5f.e((String) nd1Var.f));
        hashMap2.put("address_zip", e5f.e((String) nd1Var.h));
        hashMap2.put("address_state", e5f.e((String) nd1Var.g));
        hashMap2.put("address_country", e5f.e((String) nd1Var.i));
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
