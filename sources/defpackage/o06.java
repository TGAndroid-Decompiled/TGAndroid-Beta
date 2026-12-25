package defpackage;

import java.util.Collection;
import java.util.HashMap;
import java.util.Set;
public abstract class o06 extends b16 {
    public static o06 j(HashMap hashMap) {
        int i;
        Set entrySet = hashMap.entrySet();
        if (entrySet != null) {
            i = entrySet.size();
        } else {
            i = 4;
        }
        ?? lrVar = new lr(i);
        lrVar.F(entrySet);
        return lrVar.D();
    }

    @Override
    public final s06 i() {
        return ((yp9) this).n.keySet();
    }

    @Override
    public final Collection values() {
        return ((yp9) this).n.keySet();
    }
}
