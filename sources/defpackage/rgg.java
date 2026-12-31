package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class rgg extends e4 {
    public static final Parcelable.Creator<rgg> CREATOR = new veg((byte) 11);
    public final int a;
    public final ehg b;

    public rgg(int i, ehg ehgVar) {
        this.a = i;
        this.b = ehgVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        o8i.k(parcel, 2, this.b, i);
        o8i.s(parcel, r);
    }
}
