package defpackage;

import android.net.Uri;
import j$.util.Objects;
public final class tab {
    public final int a;
    public final long b;
    public final Uri c;
    public final cu5 d;
    public final cu5 e;

    public tab(int i, long j, Uri uri, mh9 mh9Var, mh9 mh9Var2) {
        this.a = i;
        this.b = j;
        this.c = uri;
        this.d = cu5.q(mh9Var);
        this.e = cu5.q(mh9Var2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tab)) {
            return false;
        }
        tab tabVar = (tab) obj;
        if (this.a == tabVar.a && this.b == tabVar.b && Objects.equals(this.c, tabVar.c) && Objects.equals(this.d, tabVar.d) && Objects.equals(this.e, tabVar.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), Long.valueOf(this.b), this.c, this.d, this.e);
    }
}
