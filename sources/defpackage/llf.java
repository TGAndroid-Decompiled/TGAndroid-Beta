package defpackage;

import android.util.LruCache;
import java.util.ArrayList;
public final class llf extends LruCache {
    public final fx6 a;

    public llf(fx6 fx6Var) {
        super(20);
        this.a = fx6Var;
    }

    @Override
    public final void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = this.a.g;
        Integer num = (Integer) obj;
        ix6 ix6Var = (ix6) obj2;
        ix6 ix6Var2 = (ix6) obj3;
        if (!z) {
            return;
        }
        x1f.h(arrayList);
        arrayList.add(num);
    }
}
