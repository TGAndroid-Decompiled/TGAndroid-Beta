package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class k0i extends e4 {
    public static final Parcelable.Creator<k0i> CREATOR = new avh((byte) 19);
    public final boolean a;

    public k0i(boolean z) {
        this.a = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.q(parcel, 2, 4);
        parcel.writeInt(this.a ? 1 : 0);
        o8i.s(parcel, r);
    }
}
