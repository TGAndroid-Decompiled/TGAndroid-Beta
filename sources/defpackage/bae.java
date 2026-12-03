package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class bae extends c4 {
    public static final Parcelable.Creator<bae> CREATOR = new y9e((byte) 11);
    public final int a;

    public bae(int i) {
        this.a = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        v4f.s(parcel, r);
    }
}
