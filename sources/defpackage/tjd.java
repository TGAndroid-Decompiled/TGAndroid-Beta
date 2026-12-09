package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class tjd extends c4 {
    public static final Parcelable.Creator<tjd> CREATOR = new rid((byte) 12);
    public final int a;
    public final int b;
    public final long c;
    public final long d;

    public tjd(int i, int i2, long j, long j2) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = j2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof tjd) {
            tjd tjdVar = (tjd) obj;
            if (this.a == tjdVar.a && this.b == tjdVar.b && this.c == tjdVar.c && this.d == tjdVar.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.b), Integer.valueOf(this.a), Long.valueOf(this.d), Long.valueOf(this.c)});
    }

    public final String toString() {
        StringBuilder o = lu2.o("NetworkLocationStatus: Wifi status: ", this.a, " Cell status: ", this.b, " elapsed time NS: ");
        o.append(this.d);
        o.append(" system time ms: ");
        o.append(this.c);
        return o.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        r7f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        r7f.q(parcel, 3, 8);
        parcel.writeLong(this.c);
        r7f.q(parcel, 4, 8);
        parcel.writeLong(this.d);
        r7f.s(parcel, r);
    }
}
