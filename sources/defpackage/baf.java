package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class baf extends c4 {
    public static final Parcelable.Creator<baf> CREATOR = new qdf((byte) 3);
    public final int a;

    public baf(int i) {
        this.a = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        i7f.s(parcel, r);
    }
}
