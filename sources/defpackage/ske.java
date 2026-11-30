package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ske extends c4 {
    public static final Parcelable.Creator<ske> CREATOR = new d6e((byte) 27);
    public final int a;
    public final int b;

    public ske(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        a1f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        a1f.s(parcel, r);
    }
}
