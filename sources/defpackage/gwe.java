package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class gwe extends c4 {
    public static final Parcelable.Creator<gwe> CREATOR = new uhe((byte) 27);
    public final int a;
    public final int b;

    public gwe(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        ucf.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        ucf.s(parcel, r);
    }
}
