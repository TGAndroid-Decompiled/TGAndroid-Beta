package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class iqd extends c4 {
    public static final Parcelable.Creator<iqd> CREATOR = new oqd((byte) 0);
    public final int a;

    public iqd(int i) {
        this.a = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        u3f.s(parcel, r);
    }
}
