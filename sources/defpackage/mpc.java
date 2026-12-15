package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class mpc extends c4 {
    public final int a;
    public final int b;
    public final int c;
    public static final cl6 d = new cl6("VideoInfo", null);
    public static final Parcelable.Creator<mpc> CREATOR = new k5e((byte) 9);

    public mpc(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mpc)) {
            return false;
        }
        mpc mpcVar = (mpc) obj;
        if (this.b == mpcVar.b && this.a == mpcVar.a && this.c == mpcVar.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.b), Integer.valueOf(this.a), Integer.valueOf(this.c)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        o9f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        o9f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        o9f.s(parcel, r);
    }
}
