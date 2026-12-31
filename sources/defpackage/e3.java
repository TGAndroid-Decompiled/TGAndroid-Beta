package defpackage;

import java.util.AbstractSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.RandomAccess;
public class e3 implements Iterator {
    public final byte a;
    public final Iterator b;
    public Object c;
    public final Object d;

    public e3(n3 n3Var, byte b) {
        Iterator it;
        this.a = (byte) 3;
        this.d = n3Var;
        Collection collection = n3Var.c;
        this.c = collection;
        if (collection instanceof List) {
            it = ((List) collection).listIterator();
        } else {
            it = collection.iterator();
        }
        this.b = it;
    }

    public final void a() {
        n3 n3Var = (n3) this.d;
        n3Var.g();
        if (n3Var.c == ((Collection) this.c)) {
            return;
        }
        uh.c();
    }

    public final void b() {
        byte b = this.a;
        Object obj = this.d;
        switch (b) {
            case 3:
                n3 n3Var = (n3) obj;
                n3Var.zzb();
                if (n3Var.c != ((Collection) this.c)) {
                    uh.c();
                    return;
                }
                return;
            default:
                n3 n3Var2 = (n3) obj;
                n3Var2.zzb();
                if (n3Var2.c != ((Collection) this.c)) {
                    uh.c();
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean hasNext() {
        switch (this.a) {
            case 0:
                return this.b.hasNext();
            case 1:
                return this.b.hasNext();
            case 2:
                a();
                return this.b.hasNext();
            case 3:
                b();
                return this.b.hasNext();
            case 4:
                return this.b.hasNext();
            case 5:
                b();
                return this.b.hasNext();
            case 6:
                return this.b.hasNext();
            default:
                return this.b.hasNext();
        }
    }

    @Override
    public final Object next() {
        n3 n3Var;
        n3 n3Var2;
        byte b = this.a;
        Object obj = this.d;
        Iterator it = this.b;
        switch (b) {
            case 0:
                Map.Entry entry = (Map.Entry) it.next();
                this.c = (Collection) entry.getValue();
                return ((f3) obj).b(entry);
            case 1:
                Map.Entry entry2 = (Map.Entry) it.next();
                this.c = entry2;
                return entry2.getKey();
            case 2:
                a();
                return it.next();
            case 3:
                b();
                return it.next();
            case 4:
                Map.Entry entry3 = (Map.Entry) it.next();
                this.c = (Collection) entry3.getValue();
                Object key = entry3.getKey();
                avi aviVar = (avi) ((f3) obj).e;
                List list = (List) ((Collection) entry3.getValue());
                if (list instanceof RandomAccess) {
                    n3Var = new n3(aviVar, key, list, (n3) null);
                } else {
                    n3Var = new n3(aviVar, key, list, (n3) null);
                }
                return new smg(key, n3Var);
            case 5:
                b();
                return it.next();
            case 6:
                Map.Entry entry4 = (Map.Entry) it.next();
                this.c = (Collection) entry4.getValue();
                Object key2 = entry4.getKey();
                blg blgVar = (blg) ((f3) obj).e;
                List list2 = (List) ((Collection) entry4.getValue());
                if (list2 instanceof RandomAccess) {
                    n3Var2 = new n3(blgVar, key2, list2, (n3) null);
                } else {
                    n3Var2 = new n3(blgVar, key2, list2, (n3) null);
                }
                return new kpg(key2, n3Var2);
            default:
                Map.Entry entry5 = (Map.Entry) it.next();
                this.c = entry5;
                return entry5.getKey();
        }
    }

    @Override
    public final void remove() {
        byte b = this.a;
        boolean z = false;
        Object obj = this.d;
        Iterator it = this.b;
        switch (b) {
            case 0:
                if (((Collection) this.c) != null) {
                    z = true;
                }
                a7i.p("no calls to next() since the last call to remove()", z);
                it.remove();
                ((a3) ((f3) obj).e).f -= ((Collection) this.c).size();
                ((Collection) this.c).clear();
                this.c = null;
                return;
            case 1:
                if (((Map.Entry) this.c) != null) {
                    z = true;
                }
                a7i.p("no calls to next() since the last call to remove()", z);
                Collection collection = (Collection) ((Map.Entry) this.c).getValue();
                it.remove();
                ((g3) obj).c.f -= collection.size();
                collection.clear();
                this.c = null;
                return;
            case 2:
                it.remove();
                n3 n3Var = (n3) obj;
                ((a3) n3Var.f).f--;
                n3Var.h();
                return;
            case 3:
                it.remove();
                n3 n3Var2 = (n3) obj;
                blg blgVar = (blg) n3Var2.f;
                blgVar.d--;
                n3Var2.l();
                return;
            case 4:
                if (((Collection) this.c) != null) {
                    z = true;
                }
                if (z) {
                    it.remove();
                    ((Collection) this.c).size();
                    ((Collection) this.c).clear();
                    this.c = null;
                    return;
                }
                une.b("no calls to next() since the last call to remove()");
                return;
            case 5:
                it.remove();
                ((n3) obj).l();
                return;
            case 6:
                if (((Collection) this.c) != null) {
                    z = true;
                }
                if (z) {
                    it.remove();
                    ((blg) ((f3) obj).e).d -= ((Collection) this.c).size();
                    ((Collection) this.c).clear();
                    this.c = null;
                    return;
                }
                une.b("no calls to next() since the last call to remove()");
                return;
            default:
                Map.Entry entry = (Map.Entry) this.c;
                if (entry != null) {
                    z = true;
                }
                if (z) {
                    Collection collection2 = (Collection) entry.getValue();
                    it.remove();
                    ((yig) obj).c.d -= collection2.size();
                    collection2.clear();
                    this.c = null;
                    return;
                }
                une.b("no calls to next() since the last call to remove()");
                return;
        }
    }

    public e3(n3 n3Var, ListIterator listIterator, char c) {
        this.a = (byte) 5;
        this.d = n3Var;
        this.c = n3Var.c;
        this.b = listIterator;
    }

    public e3(AbstractSet abstractSet, Iterator it, byte b) {
        this.a = b;
        this.b = it;
        this.d = abstractSet;
    }

    public e3(f3 f3Var, byte b) {
        this.a = (byte) 4;
        this.d = f3Var;
        this.b = ((sp2) f3Var.d).entrySet().iterator();
    }

    public e3(f3 f3Var, char c) {
        this.a = (byte) 6;
        this.d = f3Var;
        this.b = ((sp2) f3Var.d).entrySet().iterator();
    }

    public e3(n3 n3Var, ListIterator listIterator, byte b) {
        this.a = (byte) 3;
        this.d = n3Var;
        this.c = n3Var.c;
        this.b = listIterator;
    }

    public e3(n3 n3Var, char c) {
        Iterator it;
        this.a = (byte) 5;
        this.d = n3Var;
        Collection collection = n3Var.c;
        this.c = collection;
        if (collection instanceof List) {
            it = ((List) collection).listIterator();
        } else {
            it = collection.iterator();
        }
        this.b = it;
    }

    public e3(n3 n3Var) {
        Iterator it;
        this.a = (byte) 2;
        this.d = n3Var;
        Collection collection = n3Var.c;
        this.c = collection;
        if (collection instanceof List) {
            it = ((List) collection).listIterator();
        } else {
            it = collection.iterator();
        }
        this.b = it;
    }

    public e3(n3 n3Var, ListIterator listIterator) {
        this.a = (byte) 2;
        this.d = n3Var;
        this.c = n3Var.c;
        this.b = listIterator;
    }

    public e3(f3 f3Var) {
        this.a = (byte) 0;
        this.d = f3Var;
        this.b = f3Var.d.entrySet().iterator();
    }
}
