package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class d0f extends c4 {
    public static final Parcelable.Creator<d0f> CREATOR = new tue((byte) 19);
    public final boolean a;

    public d0f(boolean z) {
        this.a = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.q(parcel, 2, 4);
        parcel.writeInt(this.a ? 1 : 0);
        u6f.s(parcel, r);
    }
}
