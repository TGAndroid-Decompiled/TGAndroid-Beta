package defpackage;

import j$.util.Objects;
public final class aba extends na {
    public final cba c;
    public final String d;

    public aba(int i, String str) {
        super(i, false);
        this.d = str;
        this.c = null;
    }

    public final boolean equals(Object obj) {
        cba cbaVar;
        if (this == obj) {
            return true;
        }
        if (obj == null || aba.class != obj.getClass()) {
            return false;
        }
        aba abaVar = (aba) obj;
        if (this.a != abaVar.a) {
            return false;
        }
        String str = this.d;
        if (str != null) {
            return Objects.equals(str, abaVar.d);
        }
        cba cbaVar2 = this.c;
        if (cbaVar2 == null || (cbaVar = abaVar.c) == null || cbaVar2.d == cbaVar.d) {
            return true;
        }
        return false;
    }

    public aba(cba cbaVar) {
        super(2, false);
        this.c = cbaVar;
    }

    public aba(int i) {
        super(i, false);
        this.c = null;
    }
}
