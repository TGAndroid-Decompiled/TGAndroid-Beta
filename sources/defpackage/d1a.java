package defpackage;

import j$.util.Objects;
public final class d1a extends na {
    public final f1a c;
    public final String d;

    public d1a(int i, String str) {
        super(i, false);
        this.d = str;
        this.c = null;
    }

    public final boolean equals(Object obj) {
        f1a f1aVar;
        if (this == obj) {
            return true;
        }
        if (obj == null || d1a.class != obj.getClass()) {
            return false;
        }
        d1a d1aVar = (d1a) obj;
        if (this.a != d1aVar.a) {
            return false;
        }
        String str = this.d;
        if (str != null) {
            return Objects.equals(str, d1aVar.d);
        }
        f1a f1aVar2 = this.c;
        if (f1aVar2 == null || (f1aVar = d1aVar.c) == null || f1aVar2.d == f1aVar.d) {
            return true;
        }
        return false;
    }

    public d1a(f1a f1aVar) {
        super(2, false);
        this.c = f1aVar;
    }

    public d1a(int i) {
        super(i, false);
        this.c = null;
    }
}
