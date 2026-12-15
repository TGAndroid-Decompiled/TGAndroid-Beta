package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class k5e extends c4 {
    public static final Parcelable.Creator<k5e> CREATOR = new y4e((byte) 1);
    public final int a;
    public final int b;

    public k5e(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        c9f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        c9f.s(parcel, r);
    }
}
