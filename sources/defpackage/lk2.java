package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class lk2 extends c4 {
    public static final Parcelable.Creator<lk2> CREATOR = new y41((byte) 6);
    public final boolean a;

    public lk2(boolean z) {
        this.a = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = n0i.r(parcel, 20293);
        n0i.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        n0i.s(parcel, r);
    }
}
