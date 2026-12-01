package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class lxe extends c4 {
    public static final Parcelable.Creator<lxe> CREATOR = new ase((byte) 19);
    public final boolean a;

    public lxe(boolean z) {
        this.a = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.q(parcel, 2, 4);
        parcel.writeInt(this.a ? 1 : 0);
        y3f.s(parcel, r);
    }
}
