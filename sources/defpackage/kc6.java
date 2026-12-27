package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class kc6 extends c4 {
    public static final Parcelable.Creator<kc6> CREATOR = new qrh((byte) 2);
    public final long a;
    public final int b;
    public final boolean c;
    public final String d;
    public final zyf e;

    public kc6(long j, int i, boolean z, String str, zyf zyfVar) {
        this.a = j;
        this.b = i;
        this.c = z;
        this.d = str;
        this.e = zyfVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof kc6)) {
            return false;
        }
        kc6 kc6Var = (kc6) obj;
        if (this.a != kc6Var.a || this.b != kc6Var.b || this.c != kc6Var.c || !a3h.a(this.d, kc6Var.d) || !a3h.a(this.e, kc6Var.e)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), Integer.valueOf(this.b), Boolean.valueOf(this.c)});
    }

    public final String toString() {
        String str;
        StringBuilder s = kl4.s("LastLocationRequest[");
        long j = this.a;
        if (j != Long.MAX_VALUE) {
            s.append("maxAge=");
            o1g.a(j, s);
        }
        int i = this.b;
        if (i != 0) {
            s.append(", ");
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        str = "GRANULARITY_FINE";
                    } else {
                        lf8.d();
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
        zyf zyfVar = this.e;
        if (zyfVar != null) {
            s.append(", impersonation=");
            s.append(zyfVar);
        }
        s.append(']');
        return s.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        g6h.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        g6h.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        g6h.l(parcel, 4, this.d);
        g6h.k(parcel, 5, this.e, i);
        g6h.s(parcel, r);
    }
}
