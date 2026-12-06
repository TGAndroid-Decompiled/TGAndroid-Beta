package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ok2 extends c4 {
    public static final Parcelable.Creator<ok2> CREATOR = new k41((byte) 8);
    public final boolean a;

    public ok2(boolean z) {
        this.a = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = u6f.r(parcel, 20293);
        u6f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        u6f.s(parcel, r);
    }
}
