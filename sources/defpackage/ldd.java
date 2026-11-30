package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class ldd extends c4 {
    public static final Parcelable.Creator<ldd> CREATOR = new jcd((byte) 12);
    public final int a;
    public final int b;
    public final long c;
    public final long d;

    public ldd(int i, int i2, long j, long j2) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = j2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ldd) {
            ldd lddVar = (ldd) obj;
            if (this.a == lddVar.a && this.b == lddVar.b && this.c == lddVar.c && this.d == lddVar.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.b), Integer.valueOf(this.a), Long.valueOf(this.d), Long.valueOf(this.c)});
    }

    public final String toString() {
        StringBuilder p = ks2.p("NetworkLocationStatus: Wifi status: ", this.a, " Cell status: ", this.b, " elapsed time NS: ");
        p.append(this.d);
        p.append(" system time ms: ");
        p.append(this.c);
        return p.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        a1f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        a1f.q(parcel, 3, 8);
        parcel.writeLong(this.c);
        a1f.q(parcel, 4, 8);
        parcel.writeLong(this.d);
        a1f.s(parcel, r);
    }
}
