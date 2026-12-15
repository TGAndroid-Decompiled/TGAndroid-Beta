package defpackage;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
public abstract class uaf {
    public static HashMap a(ne1 ne1Var) {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        hashMap2.put("number", waf.e((String) ne1Var.a));
        hashMap2.put("cvc", waf.e((String) ne1Var.b));
        hashMap2.put("exp_month", (Integer) ne1Var.m);
        hashMap2.put("exp_year", (Integer) ne1Var.n);
        hashMap2.put("name", waf.e((String) ne1Var.c));
        hashMap2.put("currency", waf.e((String) ne1Var.l));
        hashMap2.put("address_line1", waf.e((String) ne1Var.d));
        hashMap2.put("address_line2", waf.e((String) ne1Var.e));
        hashMap2.put("address_city", waf.e((String) ne1Var.f));
        hashMap2.put("address_zip", waf.e((String) ne1Var.h));
        hashMap2.put("address_state", waf.e((String) ne1Var.g));
        hashMap2.put("address_country", waf.e((String) ne1Var.i));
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
