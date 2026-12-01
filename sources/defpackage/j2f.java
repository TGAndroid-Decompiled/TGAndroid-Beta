package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class j2f extends c4 {
    public static final Parcelable.Creator<j2f> CREATOR = new ase((byte) 5);
    public int a;
    public boolean b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        int i2 = this.a;
        y3f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        boolean z = this.b;
        y3f.q(parcel, 3, 4);
        parcel.writeInt(z ? 1 : 0);
        y3f.s(parcel, r);
    }
}
