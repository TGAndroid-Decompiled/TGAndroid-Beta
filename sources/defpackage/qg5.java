package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class qg5 extends c4 {
    public static final Parcelable.Creator<qg5> CREATOR = new opd((byte) 3);
    public final String a;
    public final byte[] b;
    public final int c;

    public qg5(int i, String str, byte[] bArr) {
        this.a = str;
        this.b = bArr;
        this.c = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.l(parcel, 2, this.a);
        u2f.c(parcel, 3, this.b);
        u2f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        u2f.s(parcel, r);
    }
}
