package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class qh0 extends c4 {
    public static final Parcelable.Creator<qh0> CREATOR = new w8f((byte) 21);
    public int a;
    public String b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        int i2 = this.a;
        nlf.q(parcel, 2, 4);
        parcel.writeInt(i2);
        nlf.l(parcel, 3, this.b);
        nlf.s(parcel, r);
    }
}
