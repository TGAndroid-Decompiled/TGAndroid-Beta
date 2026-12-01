package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class dgd extends c4 {
    public static final Parcelable.Creator<dgd> CREATOR = new bfd((byte) 12);
    public final int a;
    public final int b;
    public final long c;
    public final long d;

    public dgd(int i, int i2, long j, long j2) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = j2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof dgd) {
            dgd dgdVar = (dgd) obj;
            if (this.a == dgdVar.a && this.b == dgdVar.b && this.c == dgdVar.c && this.d == dgdVar.d) {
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
        int r = u3f.r(parcel, 20293);
        u3f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        u3f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        u3f.q(parcel, 3, 8);
        parcel.writeLong(this.c);
        u3f.q(parcel, 4, 8);
        parcel.writeLong(this.d);
        u3f.s(parcel, r);
    }
}
