package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class o2h extends c4 {
    public static final Parcelable.Creator<o2h> CREATOR = new pvg((byte) 27);
    public final int a;
    public final weh b;

    public o2h(int i, weh wehVar) {
        this.a = i;
        this.b = wehVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        n0i.k(parcel, 3, this.b, i);
        n0i.s(parcel, r);
    }
}
