package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class h8g extends c4 {
    public static final Parcelable.Creator<h8g> CREATOR = new f7g((byte) 12);
    public final int a;
    public final int b;
    public final long c;
    public final long d;

    public h8g(int i, int i2, long j, long j2) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = j2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h8g) {
            h8g h8gVar = (h8g) obj;
            if (this.a == h8gVar.a && this.b == h8gVar.b && this.c == h8gVar.c && this.d == h8gVar.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.b), Integer.valueOf(this.a), Long.valueOf(this.d), Long.valueOf(this.c)});
    }

    public final String toString() {
        StringBuilder p = du2.p("NetworkLocationStatus: Wifi status: ", this.a, " Cell status: ", this.b, " elapsed time NS: ");
        p.append(this.d);
        p.append(" system time ms: ");
        p.append(this.c);
        return p.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        wwh.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        wwh.q(parcel, 3, 8);
        parcel.writeLong(this.c);
        wwh.q(parcel, 4, 8);
        parcel.writeLong(this.d);
        wwh.s(parcel, r);
    }
}
