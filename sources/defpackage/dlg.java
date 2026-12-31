package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class dlg extends e4 {
    public static final Parcelable.Creator<dlg> CREATOR = new pig((byte) 20);
    public final String a;
    public final String b;
    public final int c;
    public final int d;

    public dlg(int i, int i2, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.l(parcel, 2, this.a);
        o8i.l(parcel, 3, this.b);
        o8i.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        o8i.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        o8i.s(parcel, r);
    }
}
