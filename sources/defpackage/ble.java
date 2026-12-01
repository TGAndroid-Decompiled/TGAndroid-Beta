package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ble extends c4 {
    public static final Parcelable.Creator<ble> CREATOR = new w8e((byte) 17);
    public final int a;
    public final pzd b;

    public ble(int i, pzd pzdVar) {
        this.a = i;
        this.b = pzdVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        u3f.k(parcel, 3, this.b, i);
        u3f.s(parcel, r);
    }
}
