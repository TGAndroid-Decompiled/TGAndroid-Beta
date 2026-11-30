package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class u5f extends c4 {
    public static final Parcelable.Creator<u5f> CREATOR = new i9f((byte) 3);
    public final int a;

    public u5f(int i) {
        this.a = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        u2f.s(parcel, r);
    }
}
