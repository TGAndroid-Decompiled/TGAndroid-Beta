package defpackage;

import java.util.Comparator;
import java.util.SortedMap;
import java.util.SortedSet;
public class l3 extends g3 implements SortedSet {
    public final rm7 d;

    public l3(rm7 rm7Var, SortedMap sortedMap) {
        super(rm7Var, sortedMap);
        this.d = rm7Var;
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
        return new l3(this.d, c().headMap(obj));
    }

    @Override
    public final Object last() {
        return c().lastKey();
    }

    public SortedSet subSet(Object obj, Object obj2) {
        return new l3(this.d, c().subMap(obj, obj2));
    }

    public SortedSet tailSet(Object obj) {
        return new l3(this.d, c().tailMap(obj));
    }
}
