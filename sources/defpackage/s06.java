package defpackage;

import java.util.Collection;
import java.util.HashMap;
import java.util.Set;
public abstract class s06 extends f16 {
    public static s06 j(HashMap hashMap) {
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
    public final w06 i() {
        return ((yq9) this).n.keySet();
    }

    @Override
    public final Collection values() {
        return ((yq9) this).n.keySet();
    }
}
