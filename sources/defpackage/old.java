package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class old extends c4 {
    public static final Parcelable.Creator<old> CREATOR = new mkd((byte) 12);
    public final int a;
    public final int b;
    public final long c;
    public final long d;

    public old(int i, int i2, long j, long j2) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = j2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof old) {
            old oldVar = (old) obj;
            if (this.a == oldVar.a && this.b == oldVar.b && this.c == oldVar.c && this.d == oldVar.d) {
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
        int r = m9f.r(parcel, 20293);
        m9f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        m9f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        m9f.q(parcel, 3, 8);
        parcel.writeLong(this.c);
        m9f.q(parcel, 4, 8);
        parcel.writeLong(this.d);
        m9f.s(parcel, r);
    }
}
