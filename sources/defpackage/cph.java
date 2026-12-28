package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class cph extends c4 {
    public static final Parcelable.Creator<cph> CREATOR = new sjh((byte) 19);
    public final boolean a;

    public cph(boolean z) {
        this.a = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.q(parcel, 2, 4);
        parcel.writeInt(this.a ? 1 : 0);
        wwh.s(parcel, r);
    }
}
