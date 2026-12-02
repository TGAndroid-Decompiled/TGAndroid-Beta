package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class l36 extends c4 {
    public static final Parcelable.Creator<l36> CREATOR = new frf((byte) 2);
    public final long a;
    public final int b;
    public final boolean c;
    public final String d;
    public final lyd e;

    public l36(long j, int i, boolean z, String str, lyd lydVar) {
        this.a = j;
        this.b = i;
        this.c = z;
        this.d = str;
        this.e = lydVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof l36)) {
            return false;
        }
        l36 l36Var = (l36) obj;
        if (this.a != l36Var.a || this.b != l36Var.b || this.c != l36Var.c || !q1f.a(this.d, l36Var.d) || !q1f.a(this.e, l36Var.e)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), Integer.valueOf(this.b), Boolean.valueOf(this.c)});
    }

    public final String toString() {
        String str;
        StringBuilder r = jg4.r("LastLocationRequest[");
        long j = this.a;
        if (j != Long.MAX_VALUE) {
            r.append("maxAge=");
            b1e.a(j, r);
        }
        int i = this.b;
        if (i != 0) {
            r.append(", ");
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        str = "GRANULARITY_FINE";
                    } else {
                        zf8.d();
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
        lyd lydVar = this.e;
        if (lydVar != null) {
            r.append(", impersonation=");
            r.append(lydVar);
        }
        r.append(']');
        return r.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        w4f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        w4f.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        w4f.l(parcel, 4, this.d);
        w4f.k(parcel, 5, this.e, i);
        w4f.s(parcel, r);
    }
}
