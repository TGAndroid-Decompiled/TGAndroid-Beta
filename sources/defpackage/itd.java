package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class itd extends c4 {
    public static final Parcelable.Creator<itd> CREATOR = new bnd((byte) 27);
    public final int a;

    public itd(int i) {
        this.a = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        i7f.s(parcel, r);
    }
}
