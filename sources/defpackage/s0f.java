package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class s0f extends c4 {
    public static final Parcelable.Creator<s0f> CREATOR = new zag((byte) 25);
    public int a;
    public String b;
    public String c;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        int i2 = this.a;
        n0i.q(parcel, 1, 4);
        parcel.writeInt(i2);
        n0i.l(parcel, 2, this.b);
        n0i.l(parcel, 3, this.c);
        n0i.s(parcel, r);
    }
}
