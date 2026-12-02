package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class cne extends c4 {
    public static final Parcelable.Creator<cne> CREATOR = new z9e((byte) 18);
    public final int a;

    public cne(int i) {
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
