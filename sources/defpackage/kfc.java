package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class kfc extends c4 {
    public static final Parcelable.Creator<kfc> CREATOR = new ynd((byte) 25);
    public int a;
    public String b;
    public String c;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        int i2 = this.a;
        ucf.q(parcel, 1, 4);
        parcel.writeInt(i2);
        ucf.l(parcel, 2, this.b);
        ucf.l(parcel, 3, this.c);
        ucf.s(parcel, r);
    }
}
