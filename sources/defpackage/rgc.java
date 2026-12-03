package defpackage;

import j$.util.Objects;
public final class rgc extends qp5 {
    public final String b;
    public final String c;

    public rgc(String str, String str2, String str3) {
        super(str);
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && rgc.class == obj.getClass()) {
                rgc rgcVar = (rgc) obj;
                if (this.a.equals(rgcVar.a) && Objects.equals(this.b, rgcVar.b) && this.c.equals(rgcVar.c)) {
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
        int j = wt2.j(527, 31, this.a);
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
