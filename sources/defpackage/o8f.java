package defpackage;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
public abstract class o8f {
    public static HashMap a(je1 je1Var) {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        hashMap2.put("number", p8f.e((String) je1Var.a));
        hashMap2.put("cvc", p8f.e((String) je1Var.b));
        hashMap2.put("exp_month", (Integer) je1Var.m);
        hashMap2.put("exp_year", (Integer) je1Var.n);
        hashMap2.put("name", p8f.e((String) je1Var.c));
        hashMap2.put("currency", p8f.e((String) je1Var.l));
        hashMap2.put("address_line1", p8f.e((String) je1Var.d));
        hashMap2.put("address_line2", p8f.e((String) je1Var.e));
        hashMap2.put("address_city", p8f.e((String) je1Var.f));
        hashMap2.put("address_zip", p8f.e((String) je1Var.h));
        hashMap2.put("address_state", p8f.e((String) je1Var.g));
        hashMap2.put("address_country", p8f.e((String) je1Var.i));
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
