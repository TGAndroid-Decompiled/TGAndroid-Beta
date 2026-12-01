package defpackage;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
public abstract class e5f {
    public static HashMap a(nd1 nd1Var) {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        hashMap2.put("number", h5f.e((String) nd1Var.a));
        hashMap2.put("cvc", h5f.e((String) nd1Var.b));
        hashMap2.put("exp_month", (Integer) nd1Var.m);
        hashMap2.put("exp_year", (Integer) nd1Var.n);
        hashMap2.put("name", h5f.e((String) nd1Var.c));
        hashMap2.put("currency", h5f.e((String) nd1Var.l));
        hashMap2.put("address_line1", h5f.e((String) nd1Var.d));
        hashMap2.put("address_line2", h5f.e((String) nd1Var.e));
        hashMap2.put("address_city", h5f.e((String) nd1Var.f));
        hashMap2.put("address_zip", h5f.e((String) nd1Var.h));
        hashMap2.put("address_state", h5f.e((String) nd1Var.g));
        hashMap2.put("address_country", h5f.e((String) nd1Var.i));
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
