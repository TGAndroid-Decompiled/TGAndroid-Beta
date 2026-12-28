package defpackage;

import java.util.Collection;
import java.util.HashMap;
import java.util.Set;
public abstract class uu5 extends hv5 {
    public static uu5 j(HashMap hashMap) {
        int i;
        Set entrySet = hashMap.entrySet();
        if (entrySet != null) {
            i = entrySet.size();
        } else {
            i = 4;
        }
        ?? wqVar = new wq(i);
        wqVar.F(entrySet);
        return wqVar.D();
    }

    @Override
    public final yu5 i() {
        return ((nh9) this).n.keySet();
    }

    @Override
    public final Collection values() {
        return ((nh9) this).n.keySet();
    }
}
