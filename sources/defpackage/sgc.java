package defpackage;

import j$.util.Objects;
public final class sgc extends sp5 {
    public final String b;
    public final String c;

    public sgc(String str, String str2, String str3) {
        super(str);
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && sgc.class == obj.getClass()) {
                sgc sgcVar = (sgc) obj;
                if (this.a.equals(sgcVar.a) && Objects.equals(this.b, sgcVar.b) && this.c.equals(sgcVar.c)) {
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
        int i2 = zt2.i(527, 31, this.a);
        String str = this.b;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        return this.c.hashCode() + ((i2 + i) * 31);
    }

    @Override
    public final String toString() {
        return this.a + ": url=" + this.c;
    }
}
