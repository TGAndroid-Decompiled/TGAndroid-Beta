package defpackage;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Set;
import java.util.SortedMap;
public final class rm7 extends a3 {
    public transient qm7 h;

    @Override
    public final Map d() {
        Map map = this.e;
        if (map instanceof NavigableMap) {
            return new h3(this, (NavigableMap) map);
        }
        if (map instanceof SortedMap) {
            return new k3(this, (SortedMap) map);
        }
        return new f3(this, map, (byte) 0);
    }

    @Override
    public final Set f() {
        Map map = this.e;
        if (map instanceof NavigableMap) {
            return new i3(this, (NavigableMap) map);
        }
        if (map instanceof SortedMap) {
            return new l3(this, (SortedMap) map);
        }
        return new g3(this, map);
    }

    @Override
    public final Collection m() {
        return (List) this.h.get();
    }
}
