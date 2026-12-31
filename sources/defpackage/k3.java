package defpackage;

import java.util.Comparator;
import java.util.SortedMap;
import java.util.SortedSet;
public class k3 extends f3 implements SortedMap {
    public SortedSet f;
    public final rm7 h;

    public k3(rm7 rm7Var, SortedMap sortedMap) {
        super(rm7Var, sortedMap, (byte) 0);
        this.h = rm7Var;
    }

    public SortedSet c() {
        return new l3(this.h, e());
    }

    @Override
    public final Comparator comparator() {
        return e().comparator();
    }

    @Override
    public SortedSet keySet() {
        SortedSet sortedSet = this.f;
        if (sortedSet == null) {
            SortedSet c = c();
            this.f = c;
            return c;
        }
        return sortedSet;
    }

    public SortedMap e() {
        return (SortedMap) this.d;
    }

    @Override
    public final Object firstKey() {
        return e().firstKey();
    }

    public SortedMap headMap(Object obj) {
        return new k3(this.h, e().headMap(obj));
    }

    @Override
    public final Object lastKey() {
        return e().lastKey();
    }

    public SortedMap subMap(Object obj, Object obj2) {
        return new k3(this.h, e().subMap(obj, obj2));
    }

    public SortedMap tailMap(Object obj) {
        return new k3(this.h, e().tailMap(obj));
    }
}
