package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class pb8 extends c4 {
    public static final Parcelable.Creator<pb8> CREATOR = new dkd((byte) 13);
    public int a;
    public String b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        int i2 = this.a;
        c9f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        c9f.l(parcel, 3, this.b);
        c9f.s(parcel, r);
    }
}
