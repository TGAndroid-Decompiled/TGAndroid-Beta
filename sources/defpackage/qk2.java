package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class qk2 extends c4 {
    public static final Parcelable.Creator<qk2> CREATOR = new f41((byte) 9);
    public final boolean a;

    public qk2(boolean z) {
        this.a = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = v4f.r(parcel, 20293);
        v4f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        v4f.s(parcel, r);
    }
}
