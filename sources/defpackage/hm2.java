package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class hm2 extends c4 {
    public static final Parcelable.Creator<hm2> CREATOR = new g51((byte) 8);
    public final boolean a;

    public hm2(boolean z) {
        this.a = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = hkf.r(parcel, 20293);
        hkf.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        hkf.s(parcel, r);
    }
}
