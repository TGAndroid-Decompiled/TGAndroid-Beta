package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class dj2 extends c4 {
    public static final Parcelable.Creator<dj2> CREATOR = new h31((byte) 8);
    public final boolean a;

    public dj2(boolean z) {
        this.a = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = u2f.r(parcel, 20293);
        u2f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        u2f.s(parcel, r);
    }
}
