package defpackage;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
public abstract class def {
    public static HashMap a(je1 je1Var) {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        hashMap2.put("number", eef.e((String) je1Var.a));
        hashMap2.put("cvc", eef.e((String) je1Var.b));
        hashMap2.put("exp_month", (Integer) je1Var.m);
        hashMap2.put("exp_year", (Integer) je1Var.n);
        hashMap2.put("name", eef.e((String) je1Var.c));
        hashMap2.put("currency", eef.e((String) je1Var.l));
        hashMap2.put("address_line1", eef.e((String) je1Var.d));
        hashMap2.put("address_line2", eef.e((String) je1Var.e));
        hashMap2.put("address_city", eef.e((String) je1Var.f));
        hashMap2.put("address_zip", eef.e((String) je1Var.h));
        hashMap2.put("address_state", eef.e((String) je1Var.g));
        hashMap2.put("address_country", eef.e((String) je1Var.i));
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
