package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ii5 extends c4 {
    public static final Parcelable.Creator<ii5> CREATOR = new srd((byte) 3);
    public final String a;
    public final byte[] b;
    public final int c;

    public ii5(int i, String str, byte[] bArr) {
        this.a = str;
        this.b = bArr;
        this.c = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.l(parcel, 2, this.a);
        w4f.c(parcel, 3, this.b);
        w4f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        w4f.s(parcel, r);
    }
}
