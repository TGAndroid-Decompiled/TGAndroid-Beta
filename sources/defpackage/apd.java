package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class apd extends c4 {
    public static final Parcelable.Creator<apd> CREATOR = new ynd((byte) 12);
    public final int a;
    public final int b;
    public final long c;
    public final long d;

    public apd(int i, int i2, long j, long j2) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = j2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof apd) {
            apd apdVar = (apd) obj;
            if (this.a == apdVar.a && this.b == apdVar.b && this.c == apdVar.c && this.d == apdVar.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.b), Integer.valueOf(this.a), Long.valueOf(this.d), Long.valueOf(this.c)});
    }

    public final String toString() {
        StringBuilder n = xu2.n("NetworkLocationStatus: Wifi status: ", this.a, " Cell status: ", this.b, " elapsed time NS: ");
        n.append(this.d);
        n.append(" system time ms: ");
        n.append(this.c);
        return n.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        ucf.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        ucf.q(parcel, 3, 8);
        parcel.writeLong(this.c);
        ucf.q(parcel, 4, 8);
        parcel.writeLong(this.d);
        ucf.s(parcel, r);
    }
}
