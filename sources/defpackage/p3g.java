package defpackage;

import android.util.LruCache;
import java.util.ArrayList;
public final class p3g extends LruCache {
    public final f67 a;

    public p3g(f67 f67Var) {
        super(20);
        this.a = f67Var;
    }

    @Override
    public final void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = (ArrayList) this.a.g;
        Integer num = (Integer) obj;
        p77 p77Var = (p77) obj2;
        p77 p77Var2 = (p77) obj3;
        if (!z) {
            return;
        }
        zkf.h(arrayList);
        arrayList.add(num);
    }
}
