package defpackage;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
public abstract class c8f {
    public static HashMap a(fe1 fe1Var) {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        hashMap2.put("number", d8f.e((String) fe1Var.a));
        hashMap2.put("cvc", d8f.e((String) fe1Var.b));
        hashMap2.put("exp_month", (Integer) fe1Var.m);
        hashMap2.put("exp_year", (Integer) fe1Var.n);
        hashMap2.put("name", d8f.e((String) fe1Var.c));
        hashMap2.put("currency", d8f.e((String) fe1Var.l));
        hashMap2.put("address_line1", d8f.e((String) fe1Var.d));
        hashMap2.put("address_line2", d8f.e((String) fe1Var.e));
        hashMap2.put("address_city", d8f.e((String) fe1Var.f));
        hashMap2.put("address_zip", d8f.e((String) fe1Var.h));
        hashMap2.put("address_state", d8f.e((String) fe1Var.g));
        hashMap2.put("address_country", d8f.e((String) fe1Var.i));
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
