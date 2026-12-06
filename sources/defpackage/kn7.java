package defpackage;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
public final class kn7 {
    public final HashMap a = new HashMap();

    public kn7(Set set) {
        HashMap hashMap = new HashMap();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            jn7 jn7Var = (jn7) it.next();
            jn7Var.getClass();
            if (this.a.containsKey(uq5.class)) {
                Integer num = (Integer) hashMap.get(uq5.class);
                r4f.h(num);
                if (num.intValue() <= 0) {
                }
            }
            this.a.put(uq5.class, jn7Var.a);
            hashMap.put(uq5.class, 0);
        }
    }
}
