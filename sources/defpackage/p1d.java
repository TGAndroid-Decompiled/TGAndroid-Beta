package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class p1d extends c4 {
    public final int a;
    public final int b;
    public final int c;
    public static final sr6 d = new sr6("VideoInfo", null);
    public static final Parcelable.Creator<p1d> CREATOR = new hie((byte) 9);

    public p1d(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p1d)) {
            return false;
        }
        p1d p1dVar = (p1d) obj;
        if (this.b == p1dVar.b && this.a == p1dVar.a && this.c == p1dVar.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.b), Integer.valueOf(this.a), Integer.valueOf(this.c)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        umf.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        umf.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        umf.s(parcel, r);
    }
}
