package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class mbe extends c4 {
    public static final Parcelable.Creator<mbe> CREATOR = new u8e((byte) 10);
    public final int a;
    public final boolean b;

    public mbe(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        ucf.q(parcel, 3, 4);
        parcel.writeInt(this.b ? 1 : 0);
        ucf.s(parcel, r);
    }
}
