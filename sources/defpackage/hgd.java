package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class hgd extends c4 {
    public static final Parcelable.Creator<hgd> CREATOR = new ffd((byte) 12);
    public final int a;
    public final int b;
    public final long c;
    public final long d;

    public hgd(int i, int i2, long j, long j2) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = j2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof hgd) {
            hgd hgdVar = (hgd) obj;
            if (this.a == hgdVar.a && this.b == hgdVar.b && this.c == hgdVar.c && this.d == hgdVar.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.b), Integer.valueOf(this.a), Long.valueOf(this.d), Long.valueOf(this.c)});
    }

    public final String toString() {
        StringBuilder o = et2.o("NetworkLocationStatus: Wifi status: ", this.a, " Cell status: ", this.b, " elapsed time NS: ");
        o.append(this.d);
        o.append(" system time ms: ");
        o.append(this.c);
        return o.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        y3f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        y3f.q(parcel, 3, 8);
        parcel.writeLong(this.c);
        y3f.q(parcel, 4, 8);
        parcel.writeLong(this.d);
        y3f.s(parcel, r);
    }
}
