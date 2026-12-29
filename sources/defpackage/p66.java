package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class p66 extends c4 {
    public static final Parcelable.Creator<p66> CREATOR = new rli((byte) 2);
    public final long a;
    public final int b;
    public final boolean c;
    public final String d;
    public final atg e;

    public p66(long j, int i, boolean z, String str, atg atgVar) {
        this.a = j;
        this.b = i;
        this.c = z;
        this.d = str;
        this.e = atgVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof p66)) {
            return false;
        }
        p66 p66Var = (p66) obj;
        if (this.a != p66Var.a || this.b != p66Var.b || this.c != p66Var.c || !kxh.a(this.d, p66Var.d) || !kxh.a(this.e, p66Var.e)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), Integer.valueOf(this.b), Boolean.valueOf(this.c)});
    }

    public final String toString() {
        String str;
        StringBuilder s = sh4.s("LastLocationRequest[");
        long j = this.a;
        if (j != Long.MAX_VALUE) {
            s.append("maxAge=");
            qvg.a(j, s);
        }
        int i = this.b;
        if (i != 0) {
            s.append(", ");
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        str = "GRANULARITY_FINE";
                    } else {
                        s98.d();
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
        atg atgVar = this.e;
        if (atgVar != null) {
            s.append(", impersonation=");
            s.append(atgVar);
        }
        s.append(']');
        return s.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        n0i.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        n0i.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        n0i.l(parcel, 4, this.d);
        n0i.k(parcel, 5, this.e, i);
        n0i.s(parcel, r);
    }
}
