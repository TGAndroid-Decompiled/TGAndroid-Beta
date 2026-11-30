package defpackage;

import j$.util.Objects;
public final class jdc extends vm5 {
    public final String b;
    public final String c;

    public jdc(String str, String str2, String str3) {
        super(str);
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && jdc.class == obj.getClass()) {
                jdc jdcVar = (jdc) obj;
                if (this.a.equals(jdcVar.a) && Objects.equals(this.b, jdcVar.b) && this.c.equals(jdcVar.c)) {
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
        int j = ks2.j(527, 31, this.a);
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
