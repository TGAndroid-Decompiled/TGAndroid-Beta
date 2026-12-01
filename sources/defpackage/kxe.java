package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class kxe extends c4 {
    public static final Parcelable.Creator<kxe> CREATOR = new zre((byte) 19);
    public final boolean a;

    public kxe(boolean z) {
        this.a = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.q(parcel, 2, 4);
        parcel.writeInt(this.a ? 1 : 0);
        x3f.s(parcel, r);
    }
}
