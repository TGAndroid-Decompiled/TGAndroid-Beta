package defpackage;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
public final class dl7 {
    public final HashMap a = new HashMap();

    public dl7(Set set) {
        HashMap hashMap = new HashMap();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            cl7 cl7Var = (cl7) it.next();
            cl7Var.getClass();
            if (this.a.containsKey(oo5.class)) {
                Integer num = (Integer) hashMap.get(oo5.class);
                r0f.h(num);
                if (num.intValue() <= 0) {
                }
            }
            this.a.put(oo5.class, cl7Var.a);
            hashMap.put(oo5.class, 0);
        }
    }
}
