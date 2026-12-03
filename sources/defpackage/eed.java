package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class eed extends c4 {
    public static final Parcelable.Creator<eed> CREATOR = new jcd((byte) 11);
    public final int a;
    public final red b;

    public eed(int i, red redVar) {
        this.a = i;
        this.b = redVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        v4f.k(parcel, 2, this.b, i);
        v4f.s(parcel, r);
    }
}
