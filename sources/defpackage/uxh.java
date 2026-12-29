package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class uxh extends c4 {
    public static final Parcelable.Creator<uxh> CREATOR = new mnh((byte) 5);
    public int a;
    public boolean b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        int i2 = this.a;
        n0i.q(parcel, 2, 4);
        parcel.writeInt(i2);
        boolean z = this.b;
        n0i.q(parcel, 3, 4);
        parcel.writeInt(z ? 1 : 0);
        n0i.s(parcel, r);
    }
}
