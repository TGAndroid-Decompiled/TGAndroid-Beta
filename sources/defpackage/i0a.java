package defpackage;

import j$.util.Objects;
public final class i0a extends ma {
    public final k0a c;
    public final String d;

    public i0a(int i, String str) {
        super(i, false);
        this.d = str;
        this.c = null;
    }

    public final boolean equals(Object obj) {
        k0a k0aVar;
        if (this == obj) {
            return true;
        }
        if (obj == null || i0a.class != obj.getClass()) {
            return false;
        }
        i0a i0aVar = (i0a) obj;
        if (this.a != i0aVar.a) {
            return false;
        }
        String str = this.d;
        if (str != null) {
            return Objects.equals(str, i0aVar.d);
        }
        k0a k0aVar2 = this.c;
        if (k0aVar2 == null || (k0aVar = i0aVar.c) == null || k0aVar2.d == k0aVar.d) {
            return true;
        }
        return false;
    }

    public i0a(k0a k0aVar) {
        super(2, false);
        this.c = k0aVar;
    }

    public i0a(int i) {
        super(i, false);
        this.c = null;
    }
}
