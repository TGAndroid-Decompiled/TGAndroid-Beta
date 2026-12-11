package defpackage;

import android.util.LruCache;
import java.util.ArrayList;
public final class qof extends LruCache {
    public final iz6 a;

    public qof(iz6 iz6Var) {
        super(20);
        this.a = iz6Var;
    }

    @Override
    public final void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = this.a.g;
        Integer num = (Integer) obj;
        lz6 lz6Var = (lz6) obj2;
        lz6 lz6Var2 = (lz6) obj3;
        if (!z) {
            return;
        }
        f5f.h(arrayList);
        arrayList.add(num);
    }
}
