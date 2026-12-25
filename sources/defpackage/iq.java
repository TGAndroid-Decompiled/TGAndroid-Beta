package defpackage;

import java.util.Arrays;
public final class iq {
    public final int a;
    public final bq b;
    public final yp c;
    public final String d;

    public iq(bq bqVar, yp ypVar, String str) {
        this.b = bqVar;
        this.c = ypVar;
        this.d = str;
        this.a = Arrays.hashCode(new Object[]{bqVar, ypVar, str});
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof iq)) {
            return false;
        }
        iq iqVar = (iq) obj;
        if (!lif.a(this.b, iqVar.b) || !lif.a(this.c, iqVar.c) || !lif.a(this.d, iqVar.d)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.a;
    }
}
