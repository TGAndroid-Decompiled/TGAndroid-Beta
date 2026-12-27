package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class ou implements Iterator, Map.Entry {
    public int a;
    public int b = -1;
    public boolean c;
    public final pu d;

    public ou(pu puVar) {
        this.d = puVar;
        this.a = puVar.c - 1;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this.c) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                int i = this.b;
                pu puVar = this.d;
                if (i46.a(key, puVar.f(i)) && i46.a(entry.getValue(), puVar.i(this.b))) {
                    return true;
                }
            }
            return false;
        }
        dld.b("This container does not support retaining Map.Entry objects");
        return false;
    }

    @Override
    public final Object getKey() {
        if (this.c) {
            return this.d.f(this.b);
        }
        dld.b("This container does not support retaining Map.Entry objects");
        return null;
    }

    @Override
    public final Object getValue() {
        if (this.c) {
            return this.d.i(this.b);
        }
        dld.b("This container does not support retaining Map.Entry objects");
        return null;
    }

    @Override
    public final boolean hasNext() {
        if (this.b < this.a) {
            return true;
        }
        return false;
    }

    @Override
    public final int hashCode() {
        int hashCode;
        int i = 0;
        if (this.c) {
            int i2 = this.b;
            pu puVar = this.d;
            Object f = puVar.f(i2);
            Object i3 = puVar.i(this.b);
            if (f == null) {
                hashCode = 0;
            } else {
                hashCode = f.hashCode();
            }
            if (i3 != null) {
                i = i3.hashCode();
            }
            return hashCode ^ i;
        }
        dld.b("This container does not support retaining Map.Entry objects");
        return 0;
    }

    @Override
    public final Object next() {
        if (hasNext()) {
            this.b++;
            this.c = true;
            return this;
        }
        ye5.p();
        return null;
    }

    @Override
    public final void remove() {
        if (this.c) {
            this.d.g(this.b);
            this.b--;
            this.a--;
            this.c = false;
            return;
        }
        dld.a();
    }

    @Override
    public final Object setValue(Object obj) {
        if (this.c) {
            return this.d.h(this.b, obj);
        }
        dld.b("This container does not support retaining Map.Entry objects");
        return null;
    }

    public final String toString() {
        return getKey() + "=" + getValue();
    }
}
