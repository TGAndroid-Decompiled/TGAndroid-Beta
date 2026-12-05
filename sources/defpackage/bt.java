package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class bt implements Iterator, Map.Entry {
    public int a;
    public int b = -1;
    public boolean c;
    public final ct d;

    public bt(ct ctVar) {
        this.d = ctVar;
        this.a = ctVar.c - 1;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this.c) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                int i = this.b;
                ct ctVar = this.d;
                if (yv5.a(key, ctVar.f(i)) && yv5.a(entry.getValue(), ctVar.i(this.b))) {
                    return true;
                }
            }
            return false;
        }
        xob.c("This container does not support retaining Map.Entry objects");
        return false;
    }

    @Override
    public final Object getKey() {
        if (this.c) {
            return this.d.f(this.b);
        }
        xob.c("This container does not support retaining Map.Entry objects");
        return null;
    }

    @Override
    public final Object getValue() {
        if (this.c) {
            return this.d.i(this.b);
        }
        xob.c("This container does not support retaining Map.Entry objects");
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
            ct ctVar = this.d;
            Object f = ctVar.f(i2);
            Object i3 = ctVar.i(this.b);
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
        xob.c("This container does not support retaining Map.Entry objects");
        return 0;
    }

    @Override
    public final Object next() {
        if (hasNext()) {
            this.b++;
            this.c = true;
            return this;
        }
        ea5.o();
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
        xob.b();
    }

    @Override
    public final Object setValue(Object obj) {
        if (this.c) {
            return this.d.h(this.b, obj);
        }
        xob.c("This container does not support retaining Map.Entry objects");
        return null;
    }

    public final String toString() {
        return getKey() + "=" + getValue();
    }
}
