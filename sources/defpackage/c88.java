package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class c88 extends c4 {
    public static final Parcelable.Creator<c88> CREATOR = new egd((byte) 13);
    public int a;
    public String b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        int i2 = this.a;
        w4f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        w4f.l(parcel, 3, this.b);
        w4f.s(parcel, r);
    }
}
