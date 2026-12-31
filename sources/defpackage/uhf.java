package defpackage;

import j$.util.Objects;
public final class uhf extends fp5 {
    public final String b;
    public final String c;

    public uhf(String str, String str2, String str3) {
        super(str);
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && uhf.class == obj.getClass()) {
                uhf uhfVar = (uhf) obj;
                if (this.a.equals(uhfVar.a) && Objects.equals(this.b, uhfVar.b) && this.c.equals(uhfVar.c)) {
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
        int k = os2.k(527, 31, this.a);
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
