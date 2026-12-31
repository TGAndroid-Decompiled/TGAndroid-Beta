package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class qjg extends e4 {
    public static final Parcelable.Creator<qjg> CREATOR = new pig((byte) 12);
    public final int a;
    public final int b;
    public final long c;
    public final long d;

    public qjg(int i, int i2, long j, long j2) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = j2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof qjg) {
            qjg qjgVar = (qjg) obj;
            if (this.a == qjgVar.a && this.b == qjgVar.b && this.c == qjgVar.c && this.d == qjgVar.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.b), Integer.valueOf(this.a), Long.valueOf(this.d), Long.valueOf(this.c)});
    }

    public final String toString() {
        StringBuilder p = os2.p("NetworkLocationStatus: Wifi status: ", this.a, " Cell status: ", this.b, " elapsed time NS: ");
        p.append(this.d);
        p.append(" system time ms: ");
        p.append(this.c);
        return p.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        o8i.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        o8i.q(parcel, 3, 8);
        parcel.writeLong(this.c);
        o8i.q(parcel, 4, 8);
        parcel.writeLong(this.d);
        o8i.s(parcel, r);
    }
}
