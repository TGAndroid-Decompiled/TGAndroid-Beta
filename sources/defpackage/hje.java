package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class hje extends c4 {
    public static final Parcelable.Creator<hje> CREATOR = new d6e((byte) 18);
    public final int a;

    public hje(int i) {
        this.a = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        a1f.s(parcel, r);
    }
}
