package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class eoe extends c4 {
    public static final Parcelable.Creator<eoe> CREATOR = new hie((byte) 24);
    public final int a;
    public final aie b;

    public eoe(int i, aie aieVar) {
        this.a = i;
        this.b = aieVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        umf.k(parcel, 3, this.b, i);
        umf.s(parcel, r);
    }
}
