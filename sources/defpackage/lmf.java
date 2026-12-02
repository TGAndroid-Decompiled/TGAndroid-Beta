package defpackage;

import android.util.LruCache;
import java.util.ArrayList;
public final class lmf extends LruCache {
    public final yx6 a;

    public lmf(yx6 yx6Var) {
        super(20);
        this.a = yx6Var;
    }

    @Override
    public final void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = this.a.g;
        Integer num = (Integer) obj;
        by6 by6Var = (by6) obj2;
        by6 by6Var2 = (by6) obj3;
        if (!z) {
            return;
        }
        v2f.h(arrayList);
        arrayList.add(num);
    }
}
