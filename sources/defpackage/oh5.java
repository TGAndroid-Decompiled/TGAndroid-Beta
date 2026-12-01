package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class oh5 extends c4 {
    public static final Parcelable.Creator<oh5> CREATOR = new rqd((byte) 3);
    public final String a;
    public final byte[] b;
    public final int c;

    public oh5(int i, String str, byte[] bArr) {
        this.a = str;
        this.b = bArr;
        this.c = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.l(parcel, 2, this.a);
        x3f.c(parcel, 3, this.b);
        x3f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        x3f.s(parcel, r);
    }
}
