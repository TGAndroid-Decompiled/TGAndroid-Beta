package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class p7f extends c4 {
    public static final Parcelable.Creator<p7f> CREATOR = new hxe((byte) 5);
    public int a;
    public boolean b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        int i2 = this.a;
        m9f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        boolean z = this.b;
        m9f.q(parcel, 3, 4);
        parcel.writeInt(z ? 1 : 0);
        m9f.s(parcel, r);
    }
}
