package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class sp5 extends c4 {
    public static final Parcelable.Creator<sp5> CREATOR = new k6e((byte) 3);
    public final String a;
    public final byte[] b;
    public final int c;

    public sp5(int i, String str, byte[] bArr) {
        this.a = str;
        this.b = bArr;
        this.c = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.l(parcel, 2, this.a);
        hkf.c(parcel, 3, this.b);
        hkf.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        hkf.s(parcel, r);
    }
}
