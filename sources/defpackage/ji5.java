package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ji5 extends c4 {
    public static final Parcelable.Creator<ji5> CREATOR = new rrd((byte) 3);
    public final String a;
    public final byte[] b;
    public final int c;

    public ji5(int i, String str, byte[] bArr) {
        this.a = str;
        this.b = bArr;
        this.c = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.l(parcel, 2, this.a);
        v4f.c(parcel, 3, this.b);
        v4f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        v4f.s(parcel, r);
    }
}
