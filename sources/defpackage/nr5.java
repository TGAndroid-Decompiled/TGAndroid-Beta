package defpackage;

import java.util.Collection;
import java.util.HashMap;
import java.util.Set;
public abstract class nr5 extends zr5 {
    public static nr5 j(HashMap hashMap) {
        int i;
        Set entrySet = hashMap.entrySet();
        if (entrySet != null) {
            i = entrySet.size();
        } else {
            i = 4;
        }
        ?? yqVar = new yq(i, (byte) 6);
        yqVar.K(entrySet);
        return yqVar.H();
    }

    @Override
    public final rr5 i() {
        return ((vd9) this).n.keySet();
    }

    @Override
    public final Collection values() {
        return ((vd9) this).n.keySet();
    }
}
