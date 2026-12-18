package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class fwd extends c4 {
    public static final Parcelable.Creator<fwd> CREATOR = new evd((byte) 12);
    public final int a;
    public final int b;
    public final long c;
    public final long d;

    public fwd(int i, int i2, long j, long j2) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = j2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof fwd) {
            fwd fwdVar = (fwd) obj;
            if (this.a == fwdVar.a && this.b == fwdVar.b && this.c == fwdVar.c && this.d == fwdVar.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.b), Integer.valueOf(this.a), Long.valueOf(this.d), Long.valueOf(this.c)});
    }

    public final String toString() {
        StringBuilder p = xv2.p("NetworkLocationStatus: Wifi status: ", this.a, " Cell status: ", this.b, " elapsed time NS: ");
        p.append(this.d);
        p.append(" system time ms: ");
        p.append(this.c);
        return p.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        hkf.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        hkf.q(parcel, 3, 8);
        parcel.writeLong(this.c);
        hkf.q(parcel, 4, 8);
        parcel.writeLong(this.d);
        hkf.s(parcel, r);
    }
}
