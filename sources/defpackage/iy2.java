package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
public final class iy2 implements Iterable {
    public final Object a = new Object();
    public final HashMap b = new HashMap();
    public Set c = Collections.EMPTY_SET;
    public List d = Collections.EMPTY_LIST;

    public final int h(ts3 ts3Var) {
        int i;
        synchronized (this.a) {
            if (this.b.containsKey(ts3Var)) {
                i = ((Integer) this.b.get(ts3Var)).intValue();
            } else {
                i = 0;
            }
        }
        return i;
    }

    public final void i(ts3 ts3Var) {
        synchronized (this.a) {
            Integer num = (Integer) this.b.get(ts3Var);
            if (num == null) {
                return;
            }
            ArrayList arrayList = new ArrayList(this.d);
            arrayList.remove(ts3Var);
            this.d = DesugarCollections.unmodifiableList(arrayList);
            int intValue = num.intValue();
            HashMap hashMap = this.b;
            if (intValue == 1) {
                hashMap.remove(ts3Var);
                HashSet hashSet = new HashSet(this.c);
                hashSet.remove(ts3Var);
                this.c = DesugarCollections.unmodifiableSet(hashSet);
            } else {
                hashMap.put(ts3Var, Integer.valueOf(num.intValue() - 1));
            }
        }
    }

    @Override
    public final Iterator iterator() {
        Iterator it;
        synchronized (this.a) {
            it = this.d.iterator();
        }
        return it;
    }
}
