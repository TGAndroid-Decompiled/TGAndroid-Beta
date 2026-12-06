package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class a46 extends c4 {
    public static final Parcelable.Creator<a46> CREATOR = new zsf((byte) 2);
    public final long a;
    public final int b;
    public final boolean c;
    public final String d;
    public final e0e e;

    public a46(long j, int i, boolean z, String str, e0e e0eVar) {
        this.a = j;
        this.b = i;
        this.c = z;
        this.d = str;
        this.e = e0eVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a46)) {
            return false;
        }
        a46 a46Var = (a46) obj;
        if (this.a != a46Var.a || this.b != a46Var.b || this.c != a46Var.c || !o3f.a(this.d, a46Var.d) || !o3f.a(this.e, a46Var.e)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), Integer.valueOf(this.b), Boolean.valueOf(this.c)});
    }

    public final String toString() {
        String str;
        StringBuilder r = xg4.r("LastLocationRequest[");
        long j = this.a;
        if (j != Long.MAX_VALUE) {
            r.append("maxAge=");
            v2e.a(j, r);
        }
        int i = this.b;
        if (i != 0) {
            r.append(", ");
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        str = "GRANULARITY_FINE";
                    } else {
                        hb8.i();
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
        e0e e0eVar = this.e;
        if (e0eVar != null) {
            r.append(", impersonation=");
            r.append(e0eVar);
        }
        r.append(']');
        return r.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        u6f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        u6f.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        u6f.l(parcel, 4, this.d);
        u6f.k(parcel, 5, this.e, i);
        u6f.s(parcel, r);
    }
}
