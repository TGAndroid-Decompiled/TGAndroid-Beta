package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class uke extends c4 {
    public final int a;
    public final int b;
    public final int c;
    public static final lr6 d = new lr6("VideoInfo", null);
    public static final Parcelable.Creator<uke> CREATOR = new n1g((byte) 9);

    public uke(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uke)) {
            return false;
        }
        uke ukeVar = (uke) obj;
        if (this.b == ukeVar.b && this.a == ukeVar.a && this.c == ukeVar.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.b), Integer.valueOf(this.a), Integer.valueOf(this.c)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        g6h.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        g6h.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        g6h.s(parcel, r);
    }
}
