package defpackage;

import android.util.LruCache;
import java.util.ArrayList;
public final class klf extends LruCache {
    public final gx6 a;

    public klf(gx6 gx6Var) {
        super(20);
        this.a = gx6Var;
    }

    @Override
    public final void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = this.a.g;
        Integer num = (Integer) obj;
        jx6 jx6Var = (jx6) obj2;
        jx6 jx6Var2 = (jx6) obj3;
        if (!z) {
            return;
        }
        w1f.h(arrayList);
        arrayList.add(num);
    }
}
