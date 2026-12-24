package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class nkf extends c4 {
    public static final Parcelable.Creator<nkf> CREATOR = new faf((byte) 5);
    public int a;
    public boolean b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        int i2 = this.a;
        umf.q(parcel, 2, 4);
        parcel.writeInt(i2);
        boolean z = this.b;
        umf.q(parcel, 3, 4);
        parcel.writeInt(z ? 1 : 0);
        umf.s(parcel, r);
    }
}
