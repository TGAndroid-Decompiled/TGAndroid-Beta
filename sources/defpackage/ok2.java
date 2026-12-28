package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ok2 extends c4 {
    public static final Parcelable.Creator<ok2> CREATOR = new x41((byte) 8);
    public final boolean a;

    public ok2(boolean z) {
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
