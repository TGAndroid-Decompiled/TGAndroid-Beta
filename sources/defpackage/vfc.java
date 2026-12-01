package defpackage;

import j$.util.Objects;
public final class vfc extends xo5 {
    public final String b;
    public final String c;

    public vfc(String str, String str2, String str3) {
        super(str);
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && vfc.class == obj.getClass()) {
                vfc vfcVar = (vfc) obj;
                if (this.a.equals(vfcVar.a) && Objects.equals(this.b, vfcVar.b) && this.c.equals(vfcVar.c)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i;
        int j = et2.j(527, 31, this.a);
        String str = this.b;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        return this.c.hashCode() + ((j + i) * 31);
    }

    @Override
    public final String toString() {
        return this.a + ": url=" + this.c;
    }
}
