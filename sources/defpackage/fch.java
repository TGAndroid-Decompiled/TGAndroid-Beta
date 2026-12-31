package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class fch extends e4 {
    public static final Parcelable.Creator<fch> CREATOR = new cch((byte) 11);
    public final int a;

    public fch(int i) {
        this.a = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        o8i.s(parcel, r);
    }
}
