package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ak5 extends c4 {
    public static final Parcelable.Creator<ak5> CREATOR = new ytd((byte) 3);
    public final String a;
    public final byte[] b;
    public final int c;

    public ak5(int i, String str, byte[] bArr) {
        this.a = str;
        this.b = bArr;
        this.c = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.l(parcel, 2, this.a);
        i7f.c(parcel, 3, this.b);
        i7f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        i7f.s(parcel, r);
    }
}
