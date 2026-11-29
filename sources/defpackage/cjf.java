package defpackage;

import android.util.LruCache;
import java.util.ArrayList;
public final class cjf extends LruCache {
    public final zv6 a;

    public cjf(zv6 zv6Var) {
        super(20);
        this.a = zv6Var;
    }

    @Override
    public final void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = this.a.g;
        Integer num = (Integer) obj;
        cw6 cw6Var = (cw6) obj2;
        cw6 cw6Var2 = (cw6) obj3;
        if (!z) {
            return;
        }
        hze.h(arrayList);
        arrayList.add(num);
    }
}
