package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class nm2 extends c4 {
    public static final Parcelable.Creator<nm2> CREATOR = new g51((byte) 9);
    public final boolean a;

    public nm2(boolean z) {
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
