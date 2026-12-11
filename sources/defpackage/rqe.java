package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class rqe extends c4 {
    public static final Parcelable.Creator<rqe> CREATOR = new fce((byte) 27);
    public final int a;
    public final int b;

    public rqe(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        i7f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        i7f.s(parcel, r);
    }
}
