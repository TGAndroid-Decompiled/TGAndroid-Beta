package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class jye extends c4 {
    public static final Parcelable.Creator<jye> CREATOR = new zse((byte) 19);
    public final boolean a;

    public jye(boolean z) {
        this.a = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.q(parcel, 2, 4);
        parcel.writeInt(this.a ? 1 : 0);
        w4f.s(parcel, r);
    }
}
