package defpackage;

import j$.util.Objects;
public final class u0a extends ma {
    public final w0a c;
    public final String d;

    public u0a(int i, String str) {
        super(i, false);
        this.d = str;
        this.c = null;
    }

    public final boolean equals(Object obj) {
        w0a w0aVar;
        if (this == obj) {
            return true;
        }
        if (obj == null || u0a.class != obj.getClass()) {
            return false;
        }
        u0a u0aVar = (u0a) obj;
        if (this.a != u0aVar.a) {
            return false;
        }
        String str = this.d;
        if (str != null) {
            return Objects.equals(str, u0aVar.d);
        }
        w0a w0aVar2 = this.c;
        if (w0aVar2 == null || (w0aVar = u0aVar.c) == null || w0aVar2.d == w0aVar.d) {
            return true;
        }
        return false;
    }

    public u0a(w0a w0aVar) {
        super(2, false);
        this.c = w0aVar;
    }

    public u0a(int i) {
        super(i, false);
        this.c = null;
    }
}
