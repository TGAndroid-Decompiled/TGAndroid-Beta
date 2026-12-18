package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class gt7 extends c4 {
    public static final Parcelable.Creator<gt7> CREATOR = new ird((byte) 5);
    public final int a;
    public final boolean b;

    public gt7(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        hkf.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        hkf.s(parcel, r);
    }
}
