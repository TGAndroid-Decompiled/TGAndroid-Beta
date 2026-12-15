package defpackage;

import j$.util.Objects;
public final class e2a extends na {
    public final g2a c;
    public final String d;

    public e2a(int i, String str) {
        super(i, false);
        this.d = str;
        this.c = null;
    }

    public final boolean equals(Object obj) {
        g2a g2aVar;
        if (this == obj) {
            return true;
        }
        if (obj == null || e2a.class != obj.getClass()) {
            return false;
        }
        e2a e2aVar = (e2a) obj;
        if (this.a != e2aVar.a) {
            return false;
        }
        String str = this.d;
        if (str != null) {
            return Objects.equals(str, e2aVar.d);
        }
        g2a g2aVar2 = this.c;
        if (g2aVar2 == null || (g2aVar = e2aVar.c) == null || g2aVar2.d == g2aVar.d) {
            return true;
        }
        return false;
    }

    public e2a(g2a g2aVar) {
        super(2, false);
        this.c = g2aVar;
    }

    public e2a(int i) {
        super(i, false);
        this.c = null;
    }
}
