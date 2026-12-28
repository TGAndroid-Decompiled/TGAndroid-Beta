package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class vdh extends c4 {
    public static final Parcelable.Creator<vdh> CREATOR = new u0h((byte) 18);
    public final int a;

    public vdh(int i) {
        this.a = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        wwh.s(parcel, r);
    }
}
