package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class dpc extends c4 {
    public final int a;
    public final int b;
    public final int c;
    public static final zk6 d = new zk6("VideoInfo", null);
    public static final Parcelable.Creator<dpc> CREATOR = new y4e((byte) 9);

    public dpc(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dpc)) {
            return false;
        }
        dpc dpcVar = (dpc) obj;
        if (this.b == dpcVar.b && this.a == dpcVar.a && this.c == dpcVar.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.b), Integer.valueOf(this.a), Integer.valueOf(this.c)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        c9f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        c9f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        c9f.s(parcel, r);
    }
}
