package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class tke extends c4 {
    public static final Parcelable.Creator<tke> CREATOR = new y9e((byte) 14);
    public final int a;
    public final ypd b;

    public tke(int i, ypd ypdVar) {
        this.a = i;
        this.b = ypdVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        v4f.k(parcel, 3, this.b, i);
        v4f.s(parcel, r);
    }
}
