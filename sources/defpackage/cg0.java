package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class cg0 extends c4 {
    public static final Parcelable.Creator<cg0> CREATOR = new eve((byte) 2);
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String h;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.l(parcel, 2, this.a);
        i7f.l(parcel, 3, this.b);
        i7f.l(parcel, 4, this.c);
        i7f.l(parcel, 5, this.d);
        i7f.l(parcel, 6, this.e);
        i7f.l(parcel, 7, this.f);
        i7f.l(parcel, 8, this.h);
        i7f.s(parcel, r);
    }
}
