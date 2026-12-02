package defpackage;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
public final class tm7 {
    public final HashMap a = new HashMap();

    public tm7(Set set) {
        HashMap hashMap = new HashMap();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            sm7 sm7Var = (sm7) it.next();
            sm7Var.getClass();
            if (this.a.containsKey(fq5.class)) {
                Integer num = (Integer) hashMap.get(fq5.class);
                v2f.h(num);
                if (num.intValue() <= 0) {
                }
            }
            this.a.put(fq5.class, sm7Var.a);
            hashMap.put(fq5.class, 0);
        }
    }
}
