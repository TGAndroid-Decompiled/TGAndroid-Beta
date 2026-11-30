package defpackage;

import j$.util.Objects;
public final class qec extends zn5 {
    public final String b;
    public final String c;

    public qec(String str, String str2, String str3) {
        super(str);
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && qec.class == obj.getClass()) {
                qec qecVar = (qec) obj;
                if (this.a.equals(qecVar.a) && Objects.equals(this.b, qecVar.b) && this.c.equals(qecVar.c)) {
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
        int j = ls2.j(527, 31, this.a);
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
