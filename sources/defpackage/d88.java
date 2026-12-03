package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class d88 extends c4 {
    public static final Parcelable.Creator<d88> CREATOR = new dgd((byte) 15);
    public int a;
    public Bundle b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        int i2 = this.a;
        v4f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        v4f.b(parcel, 3, this.b);
        v4f.s(parcel, r);
    }
}
