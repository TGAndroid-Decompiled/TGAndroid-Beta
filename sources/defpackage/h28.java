package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class h28 extends c4 {
    public static final Parcelable.Creator<h28> CREATOR = new a7g((byte) 9);
    public final String a;
    public final int b;
    public final String c;

    public h28(String str, int i, String str2) {
        this.a = str;
        this.b = i;
        this.c = str2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.l(parcel, 2, this.a);
        nlf.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        nlf.l(parcel, 4, this.c);
        nlf.s(parcel, r);
    }
}
