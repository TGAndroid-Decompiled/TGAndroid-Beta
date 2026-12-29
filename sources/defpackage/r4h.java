package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class r4h extends c4 {
    public static final Parcelable.Creator<r4h> CREATOR = new o4h((byte) 11);
    public final int a;

    public r4h(int i) {
        this.a = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        n0i.s(parcel, r);
    }
}
