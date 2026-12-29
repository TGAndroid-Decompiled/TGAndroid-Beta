package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class el5 extends c4 {
    public static final Parcelable.Creator<el5> CREATOR = new img((byte) 3);
    public final String a;
    public final byte[] b;
    public final int c;

    public el5(int i, String str, byte[] bArr) {
        this.a = str;
        this.b = bArr;
        this.c = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.l(parcel, 2, this.a);
        n0i.c(parcel, 3, this.b);
        n0i.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        n0i.s(parcel, r);
    }
}
