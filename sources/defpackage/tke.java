package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class tke extends c4 {
    public static final Parcelable.Creator<tke> CREATOR = new a9e((byte) 16);
    public final int a;
    public final String b;

    public tke(int i, String str) {
        this.a = i;
        this.b = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        y3f.l(parcel, 3, this.b);
        y3f.s(parcel, r);
    }
}
