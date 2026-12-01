package defpackage;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
public final class cm7 {
    public final HashMap a = new HashMap();

    public cm7(Set set) {
        HashMap hashMap = new HashMap();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            bm7 bm7Var = (bm7) it.next();
            bm7Var.getClass();
            if (this.a.containsKey(kp5.class)) {
                Integer num = (Integer) hashMap.get(kp5.class);
                t1f.h(num);
                if (num.intValue() <= 0) {
                }
            }
            this.a.put(kp5.class, bm7Var.a);
            hashMap.put(kp5.class, 0);
        }
    }
}
