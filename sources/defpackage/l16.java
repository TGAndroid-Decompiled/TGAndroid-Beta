package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class l16 extends c4 {
    public static final Parcelable.Creator<l16> CREATOR = new wnf((byte) 2);
    public final long a;
    public final int b;
    public final boolean c;
    public final String d;
    public final bvd e;

    public l16(long j, int i, boolean z, String str, bvd bvdVar) {
        this.a = j;
        this.b = i;
        this.c = z;
        this.d = str;
        this.e = bvdVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof l16)) {
            return false;
        }
        l16 l16Var = (l16) obj;
        if (this.a != l16Var.a || this.b != l16Var.b || this.c != l16Var.c || !fye.a(this.d, l16Var.d) || !fye.a(this.e, l16Var.e)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), Integer.valueOf(this.b), Boolean.valueOf(this.c)});
    }

    public final String toString() {
        String str;
        StringBuilder r = te4.r("LastLocationRequest[");
        long j = this.a;
        if (j != Long.MAX_VALUE) {
            r.append("maxAge=");
            sxd.a(j, r);
        }
        int i = this.b;
        if (i != 0) {
            r.append(", ");
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        str = "GRANULARITY_FINE";
                    } else {
                        vr8.c();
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
        bvd bvdVar = this.e;
        if (bvdVar != null) {
            r.append(", impersonation=");
            r.append(bvdVar);
        }
        r.append(']');
        return r.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        m1f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        m1f.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        m1f.l(parcel, 4, this.d);
        m1f.k(parcel, 5, this.e, i);
        m1f.s(parcel, r);
    }
}
