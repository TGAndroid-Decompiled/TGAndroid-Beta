package defpackage;

import android.util.LruCache;
import java.util.ArrayList;
public final class ioi extends LruCache {
    public final kw6 a;

    public ioi(kw6 kw6Var) {
        super(20);
        this.a = kw6Var;
    }

    @Override
    public final void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = (ArrayList) this.a.g;
        Integer num = (Integer) obj;
        vx6 vx6Var = (vx6) obj2;
        vx6 vx6Var2 = (vx6) obj3;
        if (!z) {
            return;
        }
        z6i.h(arrayList);
        arrayList.add(num);
    }
}
