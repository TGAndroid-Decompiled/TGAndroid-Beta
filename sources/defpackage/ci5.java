package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ci5 extends e4 {
    public static final Parcelable.Creator<ci5> CREATOR = new xtg((byte) 3);
    public final String a;
    public final byte[] b;
    public final int c;

    public ci5(int i, String str, byte[] bArr) {
        this.a = str;
        this.b = bArr;
        this.c = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.l(parcel, 2, this.a);
        o8i.c(parcel, 3, this.b);
        o8i.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        o8i.s(parcel, r);
    }
}
