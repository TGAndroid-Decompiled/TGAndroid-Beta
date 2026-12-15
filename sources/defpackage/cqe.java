package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class cqe extends c4 {
    public static final Parcelable.Creator<cqe> CREATOR = new jee((byte) 16);
    public final int a;
    public final String b;

    public cqe(int i, String str) {
        this.a = i;
        this.b = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        o9f.l(parcel, 3, this.b);
        o9f.s(parcel, r);
    }
}
