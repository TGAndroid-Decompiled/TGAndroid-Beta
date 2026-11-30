package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class cj2 extends c4 {
    public static final Parcelable.Creator<cj2> CREATOR = new h31((byte) 8);
    public final boolean a;

    public cj2(boolean z) {
        this.a = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = a1f.r(parcel, 20293);
        a1f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        a1f.s(parcel, r);
    }
}
