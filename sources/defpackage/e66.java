package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class e66 extends c4 {
    public static final Parcelable.Creator<e66> CREATOR = new rvf((byte) 2);
    public final long a;
    public final int b;
    public final boolean c;
    public final String d;
    public final x2e e;

    public e66(long j, int i, boolean z, String str, x2e x2eVar) {
        this.a = j;
        this.b = i;
        this.c = z;
        this.d = str;
        this.e = x2eVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof e66)) {
            return false;
        }
        e66 e66Var = (e66) obj;
        if (this.a != e66Var.a || this.b != e66Var.b || this.c != e66Var.c || !l6f.a(this.d, e66Var.d) || !l6f.a(this.e, e66Var.e)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), Integer.valueOf(this.b), Boolean.valueOf(this.c)});
    }

    public final String toString() {
        String str;
        StringBuilder r = jo4.r("LastLocationRequest[");
        long j = this.a;
        if (j != Long.MAX_VALUE) {
            r.append("maxAge=");
            n5e.a(j, r);
        }
        int i = this.b;
        if (i != 0) {
            r.append(", ");
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        str = "GRANULARITY_FINE";
                    } else {
                        ld8.h();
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
        x2e x2eVar = this.e;
        if (x2eVar != null) {
            r.append(", impersonation=");
            r.append(x2eVar);
        }
        r.append(']');
        return r.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        q9f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        q9f.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        q9f.l(parcel, 4, this.d);
        q9f.k(parcel, 5, this.e, i);
        q9f.s(parcel, r);
    }
}
