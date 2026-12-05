package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class bqe extends c4 {
    public static final Parcelable.Creator<bqe> CREATOR = new obe((byte) 27);
    public final int a;
    public final int b;

    public bqe(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        q6f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        q6f.s(parcel, r);
    }
}
