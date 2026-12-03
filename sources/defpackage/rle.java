package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class rle extends c4 {
    public static final Parcelable.Creator<rle> CREATOR = new y9e((byte) 16);
    public final int a;
    public final String b;

    public rle(int i, String str) {
        this.a = i;
        this.b = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        v4f.l(parcel, 3, this.b);
        v4f.s(parcel, r);
    }
}
