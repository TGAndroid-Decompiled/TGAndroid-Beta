package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class qje extends c4 {
    public static final Parcelable.Creator<qje> CREATOR = new w7e((byte) 16);
    public final int a;
    public final String b;

    public qje(int i, String str) {
        this.a = i;
        this.b = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        u2f.l(parcel, 3, this.b);
        u2f.s(parcel, r);
    }
}
