package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class gqe extends c4 {
    public static final Parcelable.Creator<gqe> CREATOR = new tbe((byte) 27);
    public final int a;
    public final int b;

    public gqe(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        u6f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        u6f.s(parcel, r);
    }
}
