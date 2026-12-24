package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class d6f extends c4 {
    public static final Parcelable.Creator<d6f> CREATOR = new t0f((byte) 19);
    public final boolean a;

    public d6f(boolean z) {
        this.a = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.q(parcel, 2, 4);
        parcel.writeInt(this.a ? 1 : 0);
        ucf.s(parcel, r);
    }
}
