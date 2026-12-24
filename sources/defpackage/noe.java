package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class noe extends c4 {
    public static final Parcelable.Creator<noe> CREATOR = new hie((byte) 25);
    public final int a;
    public final String b;

    public noe(int i, String str) {
        this.a = i;
        this.b = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        umf.l(parcel, 3, this.b);
        umf.s(parcel, r);
    }
}
