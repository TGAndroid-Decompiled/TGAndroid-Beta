package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class g56 extends c4 {
    public static final Parcelable.Creator<g56> CREATOR = new stf((byte) 2);
    public final long a;
    public final int b;
    public final boolean c;
    public final String d;
    public final x0e e;

    public g56(long j, int i, boolean z, String str, x0e x0eVar) {
        this.a = j;
        this.b = i;
        this.c = z;
        this.d = str;
        this.e = x0eVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof g56)) {
            return false;
        }
        g56 g56Var = (g56) obj;
        if (this.a != g56Var.a || this.b != g56Var.b || this.c != g56Var.c || !m4f.a(this.d, g56Var.d) || !m4f.a(this.e, g56Var.e)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), Integer.valueOf(this.b), Boolean.valueOf(this.c)});
    }

    public final String toString() {
        String str;
        StringBuilder r = bh4.r("LastLocationRequest[");
        long j = this.a;
        if (j != Long.MAX_VALUE) {
            r.append("maxAge=");
            o3e.a(j, r);
        }
        int i = this.b;
        if (i != 0) {
            r.append(", ");
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        str = "GRANULARITY_FINE";
                    } else {
                        mc8.i();
                        return null;
                    }
                } else {
                    str = "GRANULARITY_COARSE";
                }
            } else {
                str = "GRANULARITY_PERMISSION_LEVEL";
            }
            r.append(str);
        }
        if (this.c) {
            r.append(", bypass");
        }
        String str2 = this.d;
        if (str2 != null) {
            r.append(", moduleId=");
            r.append(str2);
        }
        x0e x0eVar = this.e;
        if (x0eVar != null) {
            r.append(", impersonation=");
            r.append(x0eVar);
        }
        r.append(']');
        return r.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        r7f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        r7f.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        r7f.l(parcel, 4, this.d);
        r7f.k(parcel, 5, this.e, i);
        r7f.s(parcel, r);
    }
}
