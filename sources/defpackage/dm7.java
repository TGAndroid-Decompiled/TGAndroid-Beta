package defpackage;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
public final class dm7 {
    public final HashMap a = new HashMap();

    public dm7(Set set) {
        HashMap hashMap = new HashMap();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            cm7 cm7Var = (cm7) it.next();
            cm7Var.getClass();
            if (this.a.containsKey(lp5.class)) {
                Integer num = (Integer) hashMap.get(lp5.class);
                w1f.h(num);
                if (num.intValue() <= 0) {
                }
            }
            this.a.put(lp5.class, cm7Var.a);
            hashMap.put(lp5.class, 0);
        }
    }
}
