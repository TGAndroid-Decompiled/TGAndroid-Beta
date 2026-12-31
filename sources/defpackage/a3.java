package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.Set;
public abstract class a3 extends s3 implements Serializable {
    public final transient Map e;
    public transient int f;

    public a3(Map map) {
        a7i.f(map.isEmpty());
        this.e = map;
    }

    @Override
    public final void b() {
        Map map = this.e;
        for (Collection collection : map.values()) {
            collection.clear();
        }
        map.clear();
        this.f = 0;
    }

    @Override
    public Map d() {
        return new f3(this, this.e, (byte) 0);
    }

    @Override
    public Set f() {
        return new g3(this, this.e);
    }

    @Override
    public final Collection g() {
        return super.g();
    }

    @Override
    public final Iterator h() {
        return new c3(this, (byte) 1);
    }

    @Override
    public final Collection i(Object obj) {
        Collection collection = (Collection) this.e.get(obj);
        if (collection == null) {
            collection = m();
        }
        List list = (List) collection;
        if (list instanceof RandomAccess) {
            return new n3(this, obj, list, (n3) null);
        }
        return new n3(this, obj, list, (n3) null);
    }

    @Override
    public final int l() {
        return this.f;
    }

    public Collection m() {
        return new ArrayList(3);
    }

    public final boolean n(Object obj, Object obj2) {
        Map map = this.e;
        Collection collection = (Collection) map.get(obj);
        if (collection == null) {
            Collection m = m();
            if (m.add(obj2)) {
                this.f++;
                map.put(obj, m);
                return true;
            }
            xi7.j("New Collection violated the Collection spec");
            return false;
        } else if (!collection.add(obj2)) {
            return false;
        } else {
            this.f++;
            return true;
        }
    }
}
