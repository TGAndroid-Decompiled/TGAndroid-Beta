package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class v2f extends c4 {
    public static final Parcelable.Creator<v2f> CREATOR = new lxe((byte) 19);
    public final boolean a;

    public v2f(boolean z) {
        this.a = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.q(parcel, 2, 4);
        parcel.writeInt(this.a ? 1 : 0);
        q9f.s(parcel, r);
    }
}
