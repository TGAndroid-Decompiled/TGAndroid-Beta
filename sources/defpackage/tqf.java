package defpackage;

import android.util.LruCache;
import java.util.ArrayList;
public final class tqf extends LruCache {
    public final g07 a;

    public tqf(g07 g07Var) {
        super(20);
        this.a = g07Var;
    }

    @Override
    public final void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = this.a.g;
        Integer num = (Integer) obj;
        j07 j07Var = (j07) obj2;
        j07 j07Var2 = (j07) obj3;
        if (!z) {
            return;
        }
        j7f.h(arrayList);
        arrayList.add(num);
    }
}
