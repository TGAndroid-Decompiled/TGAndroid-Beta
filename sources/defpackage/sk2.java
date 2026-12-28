package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class sk2 extends c4 {
    public static final Parcelable.Creator<sk2> CREATOR = new x41((byte) 9);
    public final boolean a;

    public sk2(boolean z) {
        this.a = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = wwh.r(parcel, 20293);
        wwh.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        wwh.s(parcel, r);
    }
}
