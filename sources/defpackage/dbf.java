package defpackage;

import java.util.Arrays;
public final class dbf {
    public final abf a;
    public final Integer b;

    public dbf(qkc qkcVar) {
        this.a = (abf) qkcVar.b;
        this.b = (Integer) qkcVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof dbf)) {
            return false;
        }
        dbf dbfVar = (dbf) obj;
        if (txe.a(this.a, dbfVar.a) && txe.a(this.b, dbfVar.b) && txe.a(null, null) && txe.a(null, null)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
