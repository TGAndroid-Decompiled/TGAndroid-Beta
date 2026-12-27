package defpackage;

import android.util.LruCache;
import java.util.ArrayList;
public final class vmh extends LruCache {
    public final y57 a;

    public vmh(y57 y57Var) {
        super(20);
        this.a = y57Var;
    }

    @Override
    public final void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = (ArrayList) this.a.g;
        Integer num = (Integer) obj;
        i77 i77Var = (i77) obj2;
        i77 i77Var2 = (i77) obj3;
        if (!z) {
            return;
        }
        g4h.h(arrayList);
        arrayList.add(num);
    }
}
