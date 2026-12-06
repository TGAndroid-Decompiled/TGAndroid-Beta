package defpackage;

import android.util.LruCache;
import java.util.ArrayList;
public final class fof extends LruCache {
    public final py6 a;

    public fof(py6 py6Var) {
        super(20);
        this.a = py6Var;
    }

    @Override
    public final void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = this.a.g;
        Integer num = (Integer) obj;
        sy6 sy6Var = (sy6) obj2;
        sy6 sy6Var2 = (sy6) obj3;
        if (!z) {
            return;
        }
        r4f.h(arrayList);
        arrayList.add(num);
    }
}
