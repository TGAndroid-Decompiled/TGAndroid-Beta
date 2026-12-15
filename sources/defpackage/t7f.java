package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class t7f extends c4 {
    public static final Parcelable.Creator<t7f> CREATOR = new lxe((byte) 5);
    public int a;
    public boolean b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        int i2 = this.a;
        q9f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        boolean z = this.b;
        q9f.q(parcel, 3, 4);
        parcel.writeInt(z ? 1 : 0);
        q9f.s(parcel, r);
    }
}
