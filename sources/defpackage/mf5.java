package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class mf5 extends c4 {
    public static final Parcelable.Creator<mf5> CREATOR = new wnd((byte) 3);
    public final String a;
    public final byte[] b;
    public final int c;

    public mf5(int i, String str, byte[] bArr) {
        this.a = str;
        this.b = bArr;
        this.c = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.l(parcel, 2, this.a);
        a1f.c(parcel, 3, this.b);
        a1f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        a1f.s(parcel, r);
    }
}
