package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class m36 extends c4 {
    public static final Parcelable.Creator<m36> CREATOR = new erf((byte) 2);
    public final long a;
    public final int b;
    public final boolean c;
    public final String d;
    public final kyd e;

    public m36(long j, int i, boolean z, String str, kyd kydVar) {
        this.a = j;
        this.b = i;
        this.c = z;
        this.d = str;
        this.e = kydVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof m36)) {
            return false;
        }
        m36 m36Var = (m36) obj;
        if (this.a != m36Var.a || this.b != m36Var.b || this.c != m36Var.c || !p1f.a(this.d, m36Var.d) || !p1f.a(this.e, m36Var.e)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), Integer.valueOf(this.b), Boolean.valueOf(this.c)});
    }

    public final String toString() {
        String str;
        StringBuilder r = en4.r("LastLocationRequest[");
        long j = this.a;
        if (j != Long.MAX_VALUE) {
            r.append("maxAge=");
            a1e.a(j, r);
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
        kyd kydVar = this.e;
        if (kydVar != null) {
            r.append(", impersonation=");
            r.append(kydVar);
        }
        r.append(']');
        return r.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        v4f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        v4f.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        v4f.l(parcel, 4, this.d);
        v4f.k(parcel, 5, this.e, i);
        v4f.s(parcel, r);
    }
}
