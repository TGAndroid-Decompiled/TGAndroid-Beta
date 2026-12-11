package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class ljd extends c4 {
    public static final Parcelable.Creator<ljd> CREATOR = new jid((byte) 12);
    public final int a;
    public final int b;
    public final long c;
    public final long d;

    public ljd(int i, int i2, long j, long j2) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = j2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ljd) {
            ljd ljdVar = (ljd) obj;
            if (this.a == ljdVar.a && this.b == ljdVar.b && this.c == ljdVar.c && this.d == ljdVar.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.b), Integer.valueOf(this.a), Long.valueOf(this.d), Long.valueOf(this.c)});
    }

    public final String toString() {
        StringBuilder o = ku2.o("NetworkLocationStatus: Wifi status: ", this.a, " Cell status: ", this.b, " elapsed time NS: ");
        o.append(this.d);
        o.append(" system time ms: ");
        o.append(this.c);
        return o.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        i7f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        i7f.q(parcel, 3, 8);
        parcel.writeLong(this.c);
        i7f.q(parcel, 4, 8);
        parcel.writeLong(this.d);
        i7f.s(parcel, r);
    }
}
