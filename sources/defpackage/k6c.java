package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class k6c extends c4 {
    public static final Parcelable.Creator<k6c> CREATOR = new bed((byte) 25);
    public int a;
    public String b;
    public String c;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        int i2 = this.a;
        u2f.q(parcel, 1, 4);
        parcel.writeInt(i2);
        u2f.l(parcel, 2, this.b);
        u2f.l(parcel, 3, this.c);
        u2f.s(parcel, r);
    }
}
