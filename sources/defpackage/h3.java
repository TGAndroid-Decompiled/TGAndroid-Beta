package defpackage;

import java.util.Iterator;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.SortedMap;
import java.util.SortedSet;
public final class h3 extends k3 implements NavigableSet {
    public final pv7 e;

    public h3(pv7 pv7Var, NavigableMap navigableMap) {
        super(pv7Var, navigableMap);
        this.e = pv7Var;
    }

    @Override
    public final Object ceiling(Object obj) {
        return f().ceilingKey(obj);
    }

    @Override
    public final Iterator descendingIterator() {
        return ((f3) descendingSet()).iterator();
    }

    @Override
    public final NavigableSet descendingSet() {
        return new h3(this.e, f().descendingMap());
    }

    @Override
    public final Object floor(Object obj) {
        return f().floorKey(obj);
    }

    @Override
    public final NavigableMap f() {
        return (NavigableMap) ((SortedMap) this.b);
    }

    @Override
    public final NavigableSet headSet(Object obj, boolean z) {
        return new h3(this.e, f().headMap(obj, z));
    }

    @Override
    public final Object higher(Object obj) {
        return f().higherKey(obj);
    }

    @Override
    public final Object lower(Object obj) {
        return f().lowerKey(obj);
    }

    @Override
    public final Object pollFirst() {
        d3 d3Var = (d3) iterator();
        if (d3Var.hasNext()) {
            Object next = d3Var.next();
            d3Var.remove();
            return next;
        }
        return null;
    }

    @Override
    public final Object pollLast() {
        Iterator descendingIterator = descendingIterator();
        if (descendingIterator.hasNext()) {
            Object next = descendingIterator.next();
            descendingIterator.remove();
            return next;
        }
        return null;
    }

    @Override
    public final NavigableSet subSet(Object obj, boolean z, Object obj2, boolean z2) {
        return new h3(this.e, f().subMap(obj, z, obj2, z2));
    }

    @Override
    public final NavigableSet tailSet(Object obj, boolean z) {
        return new h3(this.e, f().tailMap(obj, z));
    }

    @Override
    public final SortedSet headSet(Object obj) {
        return headSet(obj, false);
    }

    @Override
    public final SortedSet subSet(Object obj, Object obj2) {
        return subSet(obj, true, obj2, false);
    }

    @Override
    public final SortedSet tailSet(Object obj) {
        return tailSet(obj, true);
    }
}
