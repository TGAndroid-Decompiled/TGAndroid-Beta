package defpackage;

import j$.util.Objects;
public final class bwc extends iy5 {
    public final String b;
    public final String c;

    public bwc(String str, String str2, String str3) {
        super(str);
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && bwc.class == obj.getClass()) {
                bwc bwcVar = (bwc) obj;
                if (this.a.equals(bwcVar.a) && Objects.equals(this.b, bwcVar.b) && this.c.equals(bwcVar.c)) {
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
        int k = ax2.k(527, 31, this.a);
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
