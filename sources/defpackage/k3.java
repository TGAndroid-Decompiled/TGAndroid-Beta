package defpackage;

import java.util.Comparator;
import java.util.SortedMap;
import java.util.SortedSet;
public class k3 extends f3 implements SortedSet {
    public final wq7 d;

    public k3(wq7 wq7Var, SortedMap sortedMap) {
        super(wq7Var, sortedMap);
        this.d = wq7Var;
    }

    public SortedMap c() {
        return (SortedMap) this.b;
    }

    @Override
    public final Comparator comparator() {
        return c().comparator();
    }

    @Override
    public final Object first() {
        return c().firstKey();
    }

    public SortedSet headSet(Object obj) {
        return new k3(this.d, c().headMap(obj));
    }

    @Override
    public final Object last() {
        return c().lastKey();
    }

    public SortedSet subSet(Object obj, Object obj2) {
        return new k3(this.d, c().subMap(obj, obj2));
    }

    public SortedSet tailSet(Object obj) {
        return new k3(this.d, c().tailMap(obj));
    }
}
