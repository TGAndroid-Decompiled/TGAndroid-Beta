package defpackage;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
public abstract class cyh {
    public static HashMap a(pe1 pe1Var) {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        hashMap2.put("number", xyh.e((String) pe1Var.a));
        hashMap2.put("cvc", xyh.e((String) pe1Var.b));
        hashMap2.put("exp_month", (Integer) pe1Var.m);
        hashMap2.put("exp_year", (Integer) pe1Var.n);
        hashMap2.put("name", xyh.e((String) pe1Var.c));
        hashMap2.put("currency", xyh.e((String) pe1Var.l));
        hashMap2.put("address_line1", xyh.e((String) pe1Var.d));
        hashMap2.put("address_line2", xyh.e((String) pe1Var.e));
        hashMap2.put("address_city", xyh.e((String) pe1Var.f));
        hashMap2.put("address_zip", xyh.e((String) pe1Var.h));
        hashMap2.put("address_state", xyh.e((String) pe1Var.g));
        hashMap2.put("address_country", xyh.e((String) pe1Var.i));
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
