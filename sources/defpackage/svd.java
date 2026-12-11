package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class svd extends c4 {
    public static final Parcelable.Creator<svd> CREATOR = new ytd((byte) 10);
    public final int a;

    public svd(int i) {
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
