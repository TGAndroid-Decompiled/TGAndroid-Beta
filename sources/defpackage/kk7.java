package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class kk7 extends e4 {
    public static final Parcelable.Creator<kk7> CREATOR = new veg((byte) 5);
    public final int a;
    public final boolean b;

    public kk7(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        o8i.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        o8i.s(parcel, r);
    }
}
