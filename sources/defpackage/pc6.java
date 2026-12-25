package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class pc6 extends c4 {
    public static final Parcelable.Creator<pc6> CREATOR = new a7g((byte) 2);
    public final long a;
    public final int b;
    public final boolean c;
    public final String d;
    public final kee e;

    public pc6(long j, int i, boolean z, String str, kee keeVar) {
        this.a = j;
        this.b = i;
        this.c = z;
        this.d = str;
        this.e = keeVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof pc6)) {
            return false;
        }
        pc6 pc6Var = (pc6) obj;
        if (this.a != pc6Var.a || this.b != pc6Var.b || this.c != pc6Var.c || !lif.a(this.d, pc6Var.d) || !lif.a(this.e, pc6Var.e)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), Integer.valueOf(this.b), Boolean.valueOf(this.c)});
    }

    public final String toString() {
        String str;
        StringBuilder s = pl4.s("LastLocationRequest[");
        long j = this.a;
        if (j != Long.MAX_VALUE) {
            s.append("maxAge=");
            zge.a(j, s);
        }
        int i = this.b;
        if (i != 0) {
            s.append(", ");
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        str = "GRANULARITY_FINE";
                    } else {
                        qe8.d();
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
        kee keeVar = this.e;
        if (keeVar != null) {
            s.append(", impersonation=");
            s.append(keeVar);
        }
        s.append(']');
        return s.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        nlf.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        nlf.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        nlf.l(parcel, 4, this.d);
        nlf.k(parcel, 5, this.e, i);
        nlf.s(parcel, r);
    }
}
