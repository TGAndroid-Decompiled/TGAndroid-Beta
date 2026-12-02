package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class cae extends c4 {
    public static final Parcelable.Creator<cae> CREATOR = new z9e((byte) 11);
    public final int a;

    public cae(int i) {
        this.a = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        w4f.s(parcel, r);
    }
}
