package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class qkd extends c4 {
    public static final Parcelable.Creator<qkd> CREATOR = new yhd((byte) 20);
    public final String a;
    public final String b;
    public final int c;
    public final int d;

    public qkd(int i, int i2, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.l(parcel, 2, this.a);
        u6f.l(parcel, 3, this.b);
        u6f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        u6f.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        u6f.s(parcel, r);
    }
}
