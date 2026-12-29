package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class slg extends c4 {
    public static final Parcelable.Creator<slg> CREATOR = new mfg((byte) 27);
    public final int a;

    public slg(int i) {
        this.a = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        n0i.s(parcel, r);
    }
}
