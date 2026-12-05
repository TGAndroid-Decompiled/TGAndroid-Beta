package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class rsd extends c4 {
    public static final Parcelable.Creator<rsd> CREATOR = new kmd((byte) 27);
    public final int a;

    public rsd(int i) {
        this.a = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        q6f.s(parcel, r);
    }
}
