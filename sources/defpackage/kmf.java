package defpackage;

import android.util.LruCache;
import java.util.ArrayList;
public final class kmf extends LruCache {
    public final zx6 a;

    public kmf(zx6 zx6Var) {
        super(20);
        this.a = zx6Var;
    }

    @Override
    public final void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = this.a.g;
        Integer num = (Integer) obj;
        cy6 cy6Var = (cy6) obj2;
        cy6 cy6Var2 = (cy6) obj3;
        if (!z) {
            return;
        }
        u2f.h(arrayList);
        arrayList.add(num);
    }
}
