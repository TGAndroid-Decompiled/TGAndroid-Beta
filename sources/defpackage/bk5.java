package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class bk5 extends c4 {
    public static final Parcelable.Creator<bk5> CREATOR = new eud((byte) 3);
    public final String a;
    public final byte[] b;
    public final int c;

    public bk5(int i, String str, byte[] bArr) {
        this.a = str;
        this.b = bArr;
        this.c = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.l(parcel, 2, this.a);
        r7f.c(parcel, 3, this.b);
        r7f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        r7f.s(parcel, r);
    }
}
