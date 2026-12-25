package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class vme extends c4 {
    public static final Parcelable.Creator<vme> CREATOR = new yge((byte) 24);
    public final int a;
    public final rge b;

    public vme(int i, rge rgeVar) {
        this.a = i;
        this.b = rgeVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        nlf.k(parcel, 3, this.b, i);
        nlf.s(parcel, r);
    }
}
