package defpackage;

import android.util.LruCache;
import java.util.ArrayList;
public final class qif extends LruCache {
    public final fv6 a;

    public qif(fv6 fv6Var) {
        super(20);
        this.a = fv6Var;
    }

    @Override
    public final void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = this.a.g;
        Integer num = (Integer) obj;
        iv6 iv6Var = (iv6) obj2;
        iv6 iv6Var2 = (iv6) obj3;
        if (!z) {
            return;
        }
        vye.h(arrayList);
        arrayList.add(num);
    }
}
