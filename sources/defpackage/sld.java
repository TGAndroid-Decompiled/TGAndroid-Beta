package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class sld extends c4 {
    public static final Parcelable.Creator<sld> CREATOR = new qkd((byte) 12);
    public final int a;
    public final int b;
    public final long c;
    public final long d;

    public sld(int i, int i2, long j, long j2) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = j2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof sld) {
            sld sldVar = (sld) obj;
            if (this.a == sldVar.a && this.b == sldVar.b && this.c == sldVar.c && this.d == sldVar.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.b), Integer.valueOf(this.a), Long.valueOf(this.d), Long.valueOf(this.c)});
    }

    public final String toString() {
        StringBuilder n = zu2.n("NetworkLocationStatus: Wifi status: ", this.a, " Cell status: ", this.b, " elapsed time NS: ");
        n.append(this.d);
        n.append(" system time ms: ");
        n.append(this.c);
        return n.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        q9f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        q9f.q(parcel, 3, 8);
        parcel.writeLong(this.c);
        q9f.q(parcel, 4, 8);
        parcel.writeLong(this.d);
        q9f.s(parcel, r);
    }
}
