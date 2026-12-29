package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class odg extends c4 {
    public static final Parcelable.Creator<odg> CREATOR = new zag((byte) 20);
    public final String a;
    public final String b;
    public final int c;
    public final int d;

    public odg(int i, int i2, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.l(parcel, 2, this.a);
        n0i.l(parcel, 3, this.b);
        n0i.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        n0i.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        n0i.s(parcel, r);
    }
}
