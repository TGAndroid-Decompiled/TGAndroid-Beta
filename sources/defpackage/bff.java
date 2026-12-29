package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class bff extends c4 {
    public final int a;
    public final int b;
    public final int c;
    public static final zl6 d = new zl6("VideoInfo", null);
    public static final Parcelable.Creator<bff> CREATOR = new pvg((byte) 9);

    public bff(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bff)) {
            return false;
        }
        bff bffVar = (bff) obj;
        if (this.b == bffVar.b && this.a == bffVar.a && this.c == bffVar.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.b), Integer.valueOf(this.a), Integer.valueOf(this.c)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        n0i.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        n0i.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        n0i.s(parcel, r);
    }
}
