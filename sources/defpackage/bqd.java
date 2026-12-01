package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class bqd extends c4 {
    public static final Parcelable.Creator<bqd> CREATOR = new ujd((byte) 27);
    public final int a;

    public bqd(int i) {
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
