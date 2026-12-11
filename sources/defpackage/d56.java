package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class d56 extends c4 {
    public static final Parcelable.Creator<d56> CREATOR = new ktf((byte) 2);
    public final long a;
    public final int b;
    public final boolean c;
    public final String d;
    public final q0e e;

    public d56(long j, int i, boolean z, String str, q0e q0eVar) {
        this.a = j;
        this.b = i;
        this.c = z;
        this.d = str;
        this.e = q0eVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof d56)) {
            return false;
        }
        d56 d56Var = (d56) obj;
        if (this.a != d56Var.a || this.b != d56Var.b || this.c != d56Var.c || !d4f.a(this.d, d56Var.d) || !d4f.a(this.e, d56Var.e)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), Integer.valueOf(this.b), Boolean.valueOf(this.c)});
    }

    public final String toString() {
        String str;
        StringBuilder r = ah4.r("LastLocationRequest[");
        long j = this.a;
        if (j != Long.MAX_VALUE) {
            r.append("maxAge=");
            h3e.a(j, r);
        }
        int i = this.b;
        if (i != 0) {
            r.append(", ");
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        str = "GRANULARITY_FINE";
                    } else {
                        dc8.i();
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
        q0e q0eVar = this.e;
        if (q0eVar != null) {
            r.append(", impersonation=");
            r.append(q0eVar);
        }
        r.append(']');
        return r.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        i7f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        i7f.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        i7f.l(parcel, 4, this.d);
        i7f.k(parcel, 5, this.e, i);
        i7f.s(parcel, r);
    }
}
