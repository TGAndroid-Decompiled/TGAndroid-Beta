package defpackage;

import j$.util.Objects;
public final class iaa extends na {
    public final kaa c;
    public final String d;

    public iaa(int i, String str) {
        super(i, false);
        this.d = str;
        this.c = null;
    }

    public final boolean equals(Object obj) {
        kaa kaaVar;
        if (this == obj) {
            return true;
        }
        if (obj == null || iaa.class != obj.getClass()) {
            return false;
        }
        iaa iaaVar = (iaa) obj;
        if (this.a != iaaVar.a) {
            return false;
        }
        String str = this.d;
        if (str != null) {
            return Objects.equals(str, iaaVar.d);
        }
        kaa kaaVar2 = this.c;
        if (kaaVar2 == null || (kaaVar = iaaVar.c) == null || kaaVar2.d == kaaVar.d) {
            return true;
        }
        return false;
    }

    public iaa(kaa kaaVar) {
        super(2, false);
        this.c = kaaVar;
    }

    public iaa(int i) {
        super(i, false);
        this.c = null;
    }
}
