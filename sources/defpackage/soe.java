package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class soe extends c4 {
    public static final Parcelable.Creator<soe> CREATOR = new xde((byte) 14);
    public final int a;
    public final wtd b;

    public soe(int i, wtd wtdVar) {
        this.a = i;
        this.b = wtdVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        c9f.k(parcel, 3, this.b, i);
        c9f.s(parcel, r);
    }
}
