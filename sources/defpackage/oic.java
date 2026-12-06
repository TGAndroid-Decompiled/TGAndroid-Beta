package defpackage;

import j$.util.Objects;
public final class oic extends gq5 {
    public final String b;
    public final String c;

    public oic(String str, String str2, String str3) {
        super(str);
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && oic.class == obj.getClass()) {
                oic oicVar = (oic) obj;
                if (this.a.equals(oicVar.a) && Objects.equals(this.b, oicVar.b) && this.c.equals(oicVar.c)) {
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
        int i2 = gu2.i(527, 31, this.a);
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
