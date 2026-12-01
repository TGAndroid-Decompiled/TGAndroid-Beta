package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class cme extends c4 {
    public static final Parcelable.Creator<cme> CREATOR = new z8e((byte) 18);
    public final int a;

    public cme(int i) {
        this.a = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        x3f.s(parcel, r);
    }
}
