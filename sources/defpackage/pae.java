package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class pae extends c4 {
    public static final Parcelable.Creator<pae> CREATOR = new g3e((byte) 28);
    public final int a;
    public final String b;

    public pae(int i, String str) {
        this.a = i;
        this.b = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        i7f.l(parcel, 3, this.b);
        i7f.s(parcel, r);
    }
}
