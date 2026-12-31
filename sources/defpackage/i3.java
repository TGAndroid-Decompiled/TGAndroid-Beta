package defpackage;

import java.util.Iterator;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.SortedMap;
import java.util.SortedSet;
public final class i3 extends l3 implements NavigableSet {
    public final rm7 e;

    public i3(rm7 rm7Var, NavigableMap navigableMap) {
        super(rm7Var, navigableMap);
        this.e = rm7Var;
    }

    @Override
    public final Object ceiling(Object obj) {
        return c().ceilingKey(obj);
    }

    @Override
    public final Iterator descendingIterator() {
        return ((g3) descendingSet()).iterator();
    }

    @Override
    public final NavigableSet descendingSet() {
        return new i3(this.e, c().descendingMap());
    }

    @Override
    public final Object floor(Object obj) {
        return c().floorKey(obj);
    }

    @Override
    public final NavigableMap c() {
        return (NavigableMap) ((SortedMap) this.b);
    }

    @Override
    public final NavigableSet headSet(Object obj, boolean z) {
        return new i3(this.e, c().headMap(obj, z));
    }

    @Override
    public final Object higher(Object obj) {
        return c().higherKey(obj);
    }

    @Override
    public final Object lower(Object obj) {
        return c().lowerKey(obj);
    }

    @Override
    public final Object pollFirst() {
        e3 e3Var = (e3) iterator();
        if (e3Var.hasNext()) {
            Object next = e3Var.next();
            e3Var.remove();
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
        return new i3(this.e, c().subMap(obj, z, obj2, z2));
    }

    @Override
    public final NavigableSet tailSet(Object obj, boolean z) {
        return new i3(this.e, c().tailMap(obj, z));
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
