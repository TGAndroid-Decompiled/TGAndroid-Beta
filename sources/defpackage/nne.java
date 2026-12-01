package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class nne extends c4 {
    public static final Parcelable.Creator<nne> CREATOR = new a9e((byte) 27);
    public final int a;
    public final int b;

    public nne(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        y3f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        y3f.s(parcel, r);
    }
}
