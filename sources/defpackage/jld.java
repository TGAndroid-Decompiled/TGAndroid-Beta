package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class jld extends c4 {
    public static final Parcelable.Creator<jld> CREATOR = new rid((byte) 20);
    public final String a;
    public final String b;
    public final int c;
    public final int d;

    public jld(int i, int i2, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.l(parcel, 2, this.a);
        r7f.l(parcel, 3, this.b);
        r7f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        r7f.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        r7f.s(parcel, r);
    }
}
