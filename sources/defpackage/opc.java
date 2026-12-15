package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class opc extends c4 {
    public final int a;
    public final int b;
    public final int c;
    public static final el6 d = new el6("VideoInfo", null);
    public static final Parcelable.Creator<opc> CREATOR = new m5e((byte) 9);

    public opc(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof opc)) {
            return false;
        }
        opc opcVar = (opc) obj;
        if (this.b == opcVar.b && this.a == opcVar.a && this.c == opcVar.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.b), Integer.valueOf(this.a), Integer.valueOf(this.c)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        q9f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        q9f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        q9f.s(parcel, r);
    }
}
