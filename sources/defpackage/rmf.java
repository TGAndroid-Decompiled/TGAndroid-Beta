package defpackage;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
public abstract class rmf {
    public static HashMap a(cg1 cg1Var) {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        hashMap2.put("number", smf.e((String) cg1Var.a));
        hashMap2.put("cvc", smf.e((String) cg1Var.b));
        hashMap2.put("exp_month", (Integer) cg1Var.m);
        hashMap2.put("exp_year", (Integer) cg1Var.n);
        hashMap2.put("name", smf.e((String) cg1Var.c));
        hashMap2.put("currency", smf.e((String) cg1Var.l));
        hashMap2.put("address_line1", smf.e((String) cg1Var.d));
        hashMap2.put("address_line2", smf.e((String) cg1Var.e));
        hashMap2.put("address_city", smf.e((String) cg1Var.f));
        hashMap2.put("address_zip", smf.e((String) cg1Var.h));
        hashMap2.put("address_state", smf.e((String) cg1Var.g));
        hashMap2.put("address_country", smf.e((String) cg1Var.i));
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
