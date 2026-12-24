package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class sc6 extends c4 {
    public static final Parcelable.Creator<sc6> CREATOR = new j8g((byte) 2);
    public final long a;
    public final int b;
    public final boolean c;
    public final String d;
    public final tfe e;

    public sc6(long j, int i, boolean z, String str, tfe tfeVar) {
        this.a = j;
        this.b = i;
        this.c = z;
        this.d = str;
        this.e = tfeVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof sc6)) {
            return false;
        }
        sc6 sc6Var = (sc6) obj;
        if (this.a != sc6Var.a || this.b != sc6Var.b || this.c != sc6Var.c || !tjf.a(this.d, sc6Var.d) || !tjf.a(this.e, sc6Var.e)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), Integer.valueOf(this.b), Boolean.valueOf(this.c)});
    }

    public final String toString() {
        String str;
        StringBuilder s = rl4.s("LastLocationRequest[");
        long j = this.a;
        if (j != Long.MAX_VALUE) {
            s.append("maxAge=");
            iie.a(j, s);
        }
        int i = this.b;
        if (i != 0) {
            s.append(", ");
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        str = "GRANULARITY_FINE";
                    } else {
                        qf8.d();
                        return null;
                    }
                } else {
                    str = "GRANULARITY_COARSE";
                }
            } else {
                str = "GRANULARITY_PERMISSION_LEVEL";
            }
            s.append(str);
        }
        if (this.c) {
            s.append(", bypass");
        }
        String str2 = this.d;
        if (str2 != null) {
            s.append(", moduleId=");
            s.append(str2);
        }
        tfe tfeVar = this.e;
        if (tfeVar != null) {
            s.append(", impersonation=");
            s.append(tfeVar);
        }
        s.append(']');
        return s.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        umf.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        umf.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        umf.l(parcel, 4, this.d);
        umf.k(parcel, 5, this.e, i);
        umf.s(parcel, r);
    }
}
