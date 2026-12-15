package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class rce extends c4 {
    public static final Parcelable.Creator<rce> CREATOR = new i5e((byte) 28);
    public final int a;
    public final String b;

    public rce(int i, String str) {
        this.a = i;
        this.b = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        m9f.l(parcel, 3, this.b);
        m9f.s(parcel, r);
    }
}
