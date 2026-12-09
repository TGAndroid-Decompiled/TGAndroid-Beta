package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ok2 extends c4 {
    public static final Parcelable.Creator<ok2> CREATOR = new p41((byte) 6);
    public final boolean a;

    public ok2(boolean z) {
        this.a = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = r7f.r(parcel, 20293);
        r7f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        r7f.s(parcel, r);
    }
}
