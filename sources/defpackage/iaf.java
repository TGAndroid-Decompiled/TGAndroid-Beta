package defpackage;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
public abstract class iaf {
    public static HashMap a(ne1 ne1Var) {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        hashMap2.put("number", kaf.e((String) ne1Var.a));
        hashMap2.put("cvc", kaf.e((String) ne1Var.b));
        hashMap2.put("exp_month", (Integer) ne1Var.m);
        hashMap2.put("exp_year", (Integer) ne1Var.n);
        hashMap2.put("name", kaf.e((String) ne1Var.c));
        hashMap2.put("currency", kaf.e((String) ne1Var.l));
        hashMap2.put("address_line1", kaf.e((String) ne1Var.d));
        hashMap2.put("address_line2", kaf.e((String) ne1Var.e));
        hashMap2.put("address_city", kaf.e((String) ne1Var.f));
        hashMap2.put("address_zip", kaf.e((String) ne1Var.h));
        hashMap2.put("address_state", kaf.e((String) ne1Var.g));
        hashMap2.put("address_country", kaf.e((String) ne1Var.i));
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
