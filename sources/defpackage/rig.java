package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class rig extends e4 {
    public static final Parcelable.Creator<rig> CREATOR = new bng((byte) 15);
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String h;
    public String n;
    public String r;
    public boolean s;
    public String w;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.l(parcel, 2, this.a);
        o8i.l(parcel, 3, this.b);
        o8i.l(parcel, 4, this.c);
        o8i.l(parcel, 5, this.d);
        o8i.l(parcel, 6, this.e);
        o8i.l(parcel, 7, this.f);
        o8i.l(parcel, 8, this.h);
        o8i.l(parcel, 9, this.n);
        o8i.l(parcel, 10, this.r);
        boolean z = this.s;
        o8i.q(parcel, 11, 4);
        parcel.writeInt(z ? 1 : 0);
        o8i.l(parcel, 12, this.w);
        o8i.s(parcel, r);
    }
}
