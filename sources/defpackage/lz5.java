package defpackage;

import java.util.Collection;
import java.util.HashMap;
import java.util.Set;
public abstract class lz5 extends yz5 {
    public static lz5 j(HashMap hashMap) {
        int i;
        Set entrySet = hashMap.entrySet();
        if (entrySet != null) {
            i = entrySet.size();
        } else {
            i = 4;
        }
        ?? lqVar = new lq(i);
        lqVar.F(entrySet);
        return lqVar.D();
    }

    @Override
    public final pz5 i() {
        return ((gp9) this).n.keySet();
    }

    @Override
    public final Collection values() {
        return ((gp9) this).n.keySet();
    }
}
