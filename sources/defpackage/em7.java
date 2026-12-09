package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class em7 extends c4 {
    public static final Parcelable.Creator<em7> CREATOR = new xed((byte) 13);
    public final int a;
    public final int b;
    public final int c;
    public final long d;
    public final long e;
    public final String f;
    public final String h;
    public final int n;
    public final int r;

    public em7(int i, int i2, int i3, long j, long j2, String str, String str2, int i4, int i5) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = j;
        this.e = j2;
        this.f = str;
        this.h = str2;
        this.n = i4;
        this.r = i5;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        r7f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        r7f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        r7f.q(parcel, 4, 8);
        parcel.writeLong(this.d);
        r7f.q(parcel, 5, 8);
        parcel.writeLong(this.e);
        r7f.l(parcel, 6, this.f);
        r7f.l(parcel, 7, this.h);
        r7f.q(parcel, 8, 4);
        parcel.writeInt(this.n);
        r7f.q(parcel, 9, 4);
        parcel.writeInt(this.r);
        r7f.s(parcel, r);
    }
}
