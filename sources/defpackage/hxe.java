package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class hxe extends c4 {
    public static final Parcelable.Creator<hxe> CREATOR = new wre((byte) 19);
    public final boolean a;

    public hxe(boolean z) {
        this.a = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.q(parcel, 2, 4);
        parcel.writeInt(this.a ? 1 : 0);
        u3f.s(parcel, r);
    }
}
