package defpackage;

import android.util.LruCache;
import java.util.ArrayList;
public final class vqf extends LruCache {
    public final h07 a;

    public vqf(h07 h07Var) {
        super(20);
        this.a = h07Var;
    }

    @Override
    public final void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = this.a.g;
        Integer num = (Integer) obj;
        k07 k07Var = (k07) obj2;
        k07 k07Var2 = (k07) obj3;
        if (!z) {
            return;
        }
        l7f.h(arrayList);
        arrayList.add(num);
    }
}
