package defpackage;

import j$.util.Objects;
public final class u9a extends na {
    public final w9a c;
    public final String d;

    public u9a(int i, String str) {
        super(i, false);
        this.d = str;
        this.c = null;
    }

    public final boolean equals(Object obj) {
        w9a w9aVar;
        if (this == obj) {
            return true;
        }
        if (obj == null || u9a.class != obj.getClass()) {
            return false;
        }
        u9a u9aVar = (u9a) obj;
        if (this.a != u9aVar.a) {
            return false;
        }
        String str = this.d;
        if (str != null) {
            return Objects.equals(str, u9aVar.d);
        }
        w9a w9aVar2 = this.c;
        if (w9aVar2 == null || (w9aVar = u9aVar.c) == null || w9aVar2.d == w9aVar.d) {
            return true;
        }
        return false;
    }

    public u9a(w9a w9aVar) {
        super(2, false);
        this.c = w9aVar;
    }

    public u9a(int i) {
        super(i, false);
        this.c = null;
    }
}
