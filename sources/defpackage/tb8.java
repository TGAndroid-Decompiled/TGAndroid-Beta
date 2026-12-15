package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class tb8 extends c4 {
    public static final Parcelable.Creator<tb8> CREATOR = new mkd((byte) 15);
    public int a;
    public Bundle b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        int i2 = this.a;
        m9f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        m9f.b(parcel, 3, this.b);
        m9f.s(parcel, r);
    }
}
