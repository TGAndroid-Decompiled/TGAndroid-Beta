package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class j2i extends c4 {
    public static final Parcelable.Creator<j2i> CREATOR = new w5i((byte) 3);
    public final int a;

    public j2i(int i) {
        this.a = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        n0i.s(parcel, r);
    }
}
