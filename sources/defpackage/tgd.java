package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class tgd extends c4 {
    public static final Parcelable.Creator<tgd> CREATOR = new bed((byte) 20);
    public final String a;
    public final String b;
    public final int c;
    public final int d;

    public tgd(int i, int i2, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.l(parcel, 2, this.a);
        u2f.l(parcel, 3, this.b);
        u2f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        u2f.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        u2f.s(parcel, r);
    }
}
