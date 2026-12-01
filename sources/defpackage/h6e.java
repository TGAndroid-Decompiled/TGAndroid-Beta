package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class h6e extends c4 {
    public static final Parcelable.Creator<h6e> CREATOR = new a0e((byte) 25);
    public final int a;
    public final String b;

    public h6e(int i, String str) {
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
