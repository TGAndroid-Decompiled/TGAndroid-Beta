package defpackage;

import j$.util.Objects;
public final class iba extends na {
    public final kba c;
    public final String d;

    public iba(int i, String str) {
        super(i, false);
        this.d = str;
        this.c = null;
    }

    public final boolean equals(Object obj) {
        kba kbaVar;
        if (this == obj) {
            return true;
        }
        if (obj == null || iba.class != obj.getClass()) {
            return false;
        }
        iba ibaVar = (iba) obj;
        if (this.a != ibaVar.a) {
            return false;
        }
        String str = this.d;
        if (str != null) {
            return Objects.equals(str, ibaVar.d);
        }
        kba kbaVar2 = this.c;
        if (kbaVar2 == null || (kbaVar = ibaVar.c) == null || kbaVar2.d == kbaVar.d) {
            return true;
        }
        return false;
    }

    public iba(kba kbaVar) {
        super(2, false);
        this.c = kbaVar;
    }

    public iba(int i) {
        super(i, false);
        this.c = null;
    }
}
