package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class did extends c4 {
    public static final Parcelable.Creator<did> CREATOR = new igd((byte) 11);
    public final int a;
    public final sid b;

    public did(int i, sid sidVar) {
        this.a = i;
        this.b = sidVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        c9f.k(parcel, 2, this.b, i);
        c9f.s(parcel, r);
    }
}
