package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class ld8 extends c4 {
    public static final Parcelable.Creator<ld8> CREATOR = new ynd((byte) 15);
    public int a;
    public Bundle b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        int i2 = this.a;
        ucf.q(parcel, 2, 4);
        parcel.writeInt(i2);
        ucf.b(parcel, 3, this.b);
        ucf.s(parcel, r);
    }
}
