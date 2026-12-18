package defpackage;

import android.util.LruCache;
import java.util.ArrayList;
public final class d1g extends LruCache {
    public final t47 a;

    public d1g(t47 t47Var) {
        super(20);
        this.a = t47Var;
    }

    @Override
    public final void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = (ArrayList) this.a.g;
        Integer num = (Integer) obj;
        d67 d67Var = (d67) obj2;
        d67 d67Var2 = (d67) obj3;
        if (!z) {
            return;
        }
        mif.h(arrayList);
        arrayList.add(num);
    }
}
