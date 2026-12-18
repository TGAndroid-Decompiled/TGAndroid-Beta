package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class g18 extends c4 {
    public static final Parcelable.Creator<g18> CREATOR = new x5g((byte) 9);
    public final String a;
    public final int b;
    public final String c;

    public g18(String str, int i, String str2) {
        this.a = str;
        this.b = i;
        this.c = str2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.l(parcel, 2, this.a);
        hkf.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        hkf.l(parcel, 4, this.c);
        hkf.s(parcel, r);
    }
}
