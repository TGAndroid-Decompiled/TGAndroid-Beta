package defpackage;

import j$.util.Objects;
public final class sfc extends wo5 {
    public final String b;
    public final String c;

    public sfc(String str, String str2, String str3) {
        super(str);
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && sfc.class == obj.getClass()) {
                sfc sfcVar = (sfc) obj;
                if (this.a.equals(sfcVar.a) && Objects.equals(this.b, sfcVar.b) && this.c.equals(sfcVar.c)) {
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
