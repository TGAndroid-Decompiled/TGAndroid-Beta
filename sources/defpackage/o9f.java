package defpackage;

import j$.util.Objects;
public final class o9f extends ms5 {
    public final String b;
    public final String c;

    public o9f(String str, String str2, String str3) {
        super(str);
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && o9f.class == obj.getClass()) {
                o9f o9fVar = (o9f) obj;
                if (this.a.equals(o9fVar.a) && Objects.equals(this.b, o9fVar.b) && this.c.equals(o9fVar.c)) {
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
        int k = eu2.k(527, 31, this.a);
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
