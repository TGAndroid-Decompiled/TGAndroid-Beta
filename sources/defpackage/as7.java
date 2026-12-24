package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
public final class as7 implements Iterable {
    public final HashMap a = new HashMap();
    public final ArrayList b = new ArrayList();

    public as7(HashMap hashMap) {
        String str = (String) hashMap.get("cookie");
        if (str != null) {
            for (String str2 : str.split(";")) {
                String[] split = str2.trim().split("=");
                if (split.length == 2) {
                    this.a.put(split[0], split[1]);
                }
            }
        }
    }

    public final void c() {
        Iterator it = this.b.iterator();
        if (!it.hasNext()) {
            return;
        }
        throw j47.l(it);
    }

    @Override
    public final Iterator iterator() {
        return this.a.keySet().iterator();
    }
}
