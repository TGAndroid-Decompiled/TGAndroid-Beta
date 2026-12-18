package defpackage;

import java.util.Comparator;
import java.util.SortedMap;
import java.util.SortedSet;
public class k3 extends f3 implements SortedSet {
    public final pv7 d;

    public k3(pv7 pv7Var, SortedMap sortedMap) {
        super(pv7Var, sortedMap);
        this.d = pv7Var;
    }

    @Override
    public final Comparator comparator() {
        return f().comparator();
    }

    public SortedMap f() {
        return (SortedMap) this.b;
    }

    @Override
    public final Object first() {
        return f().firstKey();
    }

    public SortedSet headSet(Object obj) {
        return new k3(this.d, f().headMap(obj));
    }

    @Override
    public final Object last() {
        return f().lastKey();
    }

    public SortedSet subSet(Object obj, Object obj2) {
        return new k3(this.d, f().subMap(obj, obj2));
    }

    public SortedSet tailSet(Object obj) {
        return new k3(this.d, f().tailMap(obj));
    }
}
