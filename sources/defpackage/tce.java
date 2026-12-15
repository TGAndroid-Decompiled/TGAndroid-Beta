package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class tce extends c4 {
    public static final Parcelable.Creator<tce> CREATOR = new k5e((byte) 28);
    public final int a;
    public final String b;

    public tce(int i, String str) {
        this.a = i;
        this.b = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        o9f.l(parcel, 3, this.b);
        o9f.s(parcel, r);
    }
}
