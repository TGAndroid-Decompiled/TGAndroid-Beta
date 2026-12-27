package defpackage;

import java.util.Collection;
import java.util.HashMap;
import java.util.Set;
public abstract class k06 extends x06 {
    public static k06 j(HashMap hashMap) {
        int i;
        Set entrySet = hashMap.entrySet();
        if (entrySet != null) {
            i = entrySet.size();
        } else {
            i = 4;
        }
        ?? jrVar = new jr(i);
        jrVar.G(entrySet);
        return jrVar.E();
    }

    @Override
    public final o06 i() {
        return ((sq9) this).n.keySet();
    }

    @Override
    public final Collection values() {
        return ((sq9) this).n.keySet();
    }
}
