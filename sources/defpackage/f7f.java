package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class f7f extends c4 {
    public static final Parcelable.Creator<f7f> CREATOR = new xwe((byte) 5);
    public int a;
    public boolean b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        int i2 = this.a;
        c9f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        boolean z = this.b;
        c9f.q(parcel, 3, 4);
        parcel.writeInt(z ? 1 : 0);
        c9f.s(parcel, r);
    }
}
