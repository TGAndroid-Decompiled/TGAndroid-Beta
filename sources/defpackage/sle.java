package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class sle extends c4 {
    public static final Parcelable.Creator<sle> CREATOR = new z9e((byte) 16);
    public final int a;
    public final String b;

    public sle(int i, String str) {
        this.a = i;
        this.b = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        w4f.l(parcel, 3, this.b);
        w4f.s(parcel, r);
    }
}
