package defpackage;

import android.util.LruCache;
import java.util.ArrayList;
public final class ikf extends LruCache {
    public final iw6 a;

    public ikf(iw6 iw6Var) {
        super(20);
        this.a = iw6Var;
    }

    @Override
    public final void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = this.a.g;
        Integer num = (Integer) obj;
        lw6 lw6Var = (lw6) obj2;
        lw6 lw6Var2 = (lw6) obj3;
        if (!z) {
            return;
        }
        r0f.h(arrayList);
        arrayList.add(num);
    }
}
