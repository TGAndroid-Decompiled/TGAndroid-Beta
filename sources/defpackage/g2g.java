package defpackage;

import android.util.LruCache;
import java.util.ArrayList;
public final class g2g extends LruCache {
    public final q57 a;

    public g2g(q57 q57Var) {
        super(20);
        this.a = q57Var;
    }

    @Override
    public final void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = (ArrayList) this.a.g;
        Integer num = (Integer) obj;
        a77 a77Var = (a77) obj2;
        a77 a77Var2 = (a77) obj3;
        if (!z) {
            return;
        }
        rjf.h(arrayList);
        arrayList.add(num);
    }
}
