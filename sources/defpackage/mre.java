package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class mre extends c4 {
    public static final Parcelable.Creator<mre> CREATOR = new jee((byte) 18);
    public final int a;

    public mre(int i) {
        this.a = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        o9f.s(parcel, r);
    }
}
