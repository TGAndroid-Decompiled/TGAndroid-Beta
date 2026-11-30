package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class j68 extends c4 {
    public static final Parcelable.Creator<j68> CREATOR = new bed((byte) 15);
    public int a;
    public Bundle b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        int i2 = this.a;
        u2f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        u2f.b(parcel, 3, this.b);
        u2f.s(parcel, r);
    }
}
