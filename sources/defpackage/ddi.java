package defpackage;

import android.util.LruCache;
import java.util.ArrayList;
public final class ddi extends LruCache {
    public final az6 a;

    public ddi(az6 az6Var) {
        super(20);
        this.a = az6Var;
    }

    @Override
    public final void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = (ArrayList) this.a.g;
        Integer num = (Integer) obj;
        l07 l07Var = (l07) obj2;
        l07 l07Var2 = (l07) obj3;
        if (!z) {
            return;
        }
        dvh.h(arrayList);
        arrayList.add(num);
    }
}
