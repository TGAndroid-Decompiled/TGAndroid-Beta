package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class e36 extends e4 {
    public static final Parcelable.Creator<e36> CREATOR = new cti((byte) 2);
    public final long a;
    public final int b;
    public final boolean c;
    public final String d;
    public final o0h e;

    public e36(long j, int i, boolean z, String str, o0h o0hVar) {
        this.a = j;
        this.b = i;
        this.c = z;
        this.d = str;
        this.e = o0hVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof e36)) {
            return false;
        }
        e36 e36Var = (e36) obj;
        if (this.a != e36Var.a || this.b != e36Var.b || this.c != e36Var.c || !t5i.a(this.d, e36Var.d) || !t5i.a(this.e, e36Var.e)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), Integer.valueOf(this.b), Boolean.valueOf(this.c)});
    }

    public final String toString() {
        String str;
        StringBuilder t = of4.t("LastLocationRequest[");
        long j = this.a;
        if (j != Long.MAX_VALUE) {
            t.append("maxAge=");
            e3h.a(j, t);
        }
        int i = this.b;
        if (i != 0) {
            t.append(", ");
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        str = "GRANULARITY_FINE";
                    } else {
                        h58.d();
                        return null;
                    }
                } else {
                    str = "GRANULARITY_COARSE";
                }
            } else {
                str = "GRANULARITY_PERMISSION_LEVEL";
            }
            t.append(str);
        }
        if (this.c) {
            t.append(", bypass");
        }
        String str2 = this.d;
        if (str2 != null) {
            t.append(", moduleId=");
            t.append(str2);
        }
        o0h o0hVar = this.e;
        if (o0hVar != null) {
            t.append(", impersonation=");
            t.append(o0hVar);
        }
        t.append(']');
        return t.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        o8i.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        o8i.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        o8i.l(parcel, 4, this.d);
        o8i.k(parcel, 5, this.e, i);
        o8i.s(parcel, r);
    }
}
