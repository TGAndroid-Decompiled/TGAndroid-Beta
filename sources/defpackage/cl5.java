package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class cl5 extends c4 {
    public static final Parcelable.Creator<cl5> CREATOR = new oig((byte) 3);
    public final String a;
    public final byte[] b;
    public final int c;

    public cl5(int i, String str, byte[] bArr) {
        this.a = str;
        this.b = bArr;
        this.c = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.l(parcel, 2, this.a);
        wwh.c(parcel, 3, this.b);
        wwh.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        wwh.s(parcel, r);
    }
}
