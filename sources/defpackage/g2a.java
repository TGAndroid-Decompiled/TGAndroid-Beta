package defpackage;

import j$.util.Objects;
public final class g2a extends na {
    public final i2a c;
    public final String d;

    public g2a(int i, String str) {
        super(i, false);
        this.d = str;
        this.c = null;
    }

    public final boolean equals(Object obj) {
        i2a i2aVar;
        if (this == obj) {
            return true;
        }
        if (obj == null || g2a.class != obj.getClass()) {
            return false;
        }
        g2a g2aVar = (g2a) obj;
        if (this.a != g2aVar.a) {
            return false;
        }
        String str = this.d;
        if (str != null) {
            return Objects.equals(str, g2aVar.d);
        }
        i2a i2aVar2 = this.c;
        if (i2aVar2 == null || (i2aVar = g2aVar.c) == null || i2aVar2.d == i2aVar.d) {
            return true;
        }
        return false;
    }

    public g2a(i2a i2aVar) {
        super(2, false);
        this.c = i2aVar;
    }

    public g2a(int i) {
        super(i, false);
        this.c = null;
    }
}
