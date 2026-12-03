package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class dlc extends c4 {
    public final int a;
    public final int b;
    public final int c;
    public static final ki6 d = new ki6("VideoInfo", null);
    public static final Parcelable.Creator<dlc> CREATOR = new z0e((byte) 9);

    public dlc(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dlc)) {
            return false;
        }
        dlc dlcVar = (dlc) obj;
        if (this.b == dlcVar.b && this.a == dlcVar.a && this.c == dlcVar.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.b), Integer.valueOf(this.a), Integer.valueOf(this.c)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        v4f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        v4f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        v4f.s(parcel, r);
    }
}
