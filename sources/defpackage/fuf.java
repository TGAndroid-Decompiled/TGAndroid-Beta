package defpackage;

import android.util.LruCache;
import java.util.ArrayList;
public final class fuf extends LruCache {
    public final l17 a;

    public fuf(l17 l17Var) {
        super(20);
        this.a = l17Var;
    }

    @Override
    public final void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = this.a.g;
        Integer num = (Integer) obj;
        o17 o17Var = (o17) obj2;
        o17 o17Var2 = (o17) obj3;
        if (!z) {
            return;
        }
        saf.h(arrayList);
        arrayList.add(num);
    }
}
