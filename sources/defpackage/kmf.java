package defpackage;

import android.util.LruCache;
import java.util.ArrayList;
public final class kmf extends LruCache {
    public final xx6 a;

    public kmf(xx6 xx6Var) {
        super(20);
        this.a = xx6Var;
    }

    @Override
    public final void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = this.a.g;
        Integer num = (Integer) obj;
        ay6 ay6Var = (ay6) obj2;
        ay6 ay6Var2 = (ay6) obj3;
        if (!z) {
            return;
        }
        u2f.h(arrayList);
        arrayList.add(num);
    }
}
