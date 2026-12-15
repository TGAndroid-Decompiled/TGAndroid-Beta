package defpackage;

import android.util.LruCache;
import java.util.ArrayList;
public final class jqf extends LruCache {
    public final d07 a;

    public jqf(d07 d07Var) {
        super(20);
        this.a = d07Var;
    }

    @Override
    public final void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = this.a.g;
        Integer num = (Integer) obj;
        g07 g07Var = (g07) obj2;
        g07 g07Var2 = (g07) obj3;
        if (!z) {
            return;
        }
        z6f.h(arrayList);
        arrayList.add(num);
    }
}
