package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class bfd extends c4 {
    public static final Parcelable.Creator<bfd> CREATOR = new jcd((byte) 20);
    public final String a;
    public final String b;
    public final int c;
    public final int d;

    public bfd(int i, int i2, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.l(parcel, 2, this.a);
        a1f.l(parcel, 3, this.b);
        a1f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        a1f.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        a1f.s(parcel, r);
    }
}
