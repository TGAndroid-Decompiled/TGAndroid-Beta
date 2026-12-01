package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ck2 extends c4 {
    public static final Parcelable.Creator<ck2> CREATOR = new s31((byte) 9);
    public final boolean a;

    public ck2(boolean z) {
        this.a = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = y3f.r(parcel, 20293);
        y3f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        y3f.s(parcel, r);
    }
}
