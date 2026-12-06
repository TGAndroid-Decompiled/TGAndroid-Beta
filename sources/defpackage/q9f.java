package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class q9f extends c4 {
    public static final Parcelable.Creator<q9f> CREATOR = new fdf((byte) 3);
    public final int a;

    public q9f(int i) {
        this.a = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        u6f.s(parcel, r);
    }
}
