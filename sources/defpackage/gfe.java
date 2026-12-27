package defpackage;

import j$.util.Objects;
public final class gfe extends zx5 {
    public final String b;
    public final String c;

    public gfe(String str, String str2, String str3) {
        super(str);
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && gfe.class == obj.getClass()) {
                gfe gfeVar = (gfe) obj;
                if (this.a.equals(gfeVar.a) && Objects.equals(this.b, gfeVar.b) && this.c.equals(gfeVar.c)) {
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
        int k = sw2.k(527, 31, this.a);
        String str = this.b;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        return this.c.hashCode() + ((k + i) * 31);
    }

    @Override
    public final String toString() {
        return this.a + ": url=" + this.c;
    }
}
