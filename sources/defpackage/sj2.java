package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class sj2 extends c4 {
    public static final Parcelable.Creator<sj2> CREATOR = new s31((byte) 6);
    public final boolean a;

    public sj2(boolean z) {
        this.a = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = u3f.r(parcel, 20293);
        u3f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        u3f.s(parcel, r);
    }
}
