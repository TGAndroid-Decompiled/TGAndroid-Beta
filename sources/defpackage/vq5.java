package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class vq5 extends c4 {
    public static final Parcelable.Creator<vq5> CREATOR = new q7e((byte) 3);
    public final String a;
    public final byte[] b;
    public final int c;

    public vq5(int i, String str, byte[] bArr) {
        this.a = str;
        this.b = bArr;
        this.c = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.l(parcel, 2, this.a);
        nlf.c(parcel, 3, this.b);
        nlf.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        nlf.s(parcel, r);
    }
}
