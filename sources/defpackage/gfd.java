package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class gfd extends c4 {
    public static final Parcelable.Creator<gfd> CREATOR = new ujd((byte) 15);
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
        int r = x3f.r(parcel, 20293);
        x3f.l(parcel, 2, this.a);
        x3f.l(parcel, 3, this.b);
        x3f.l(parcel, 4, this.c);
        x3f.l(parcel, 5, this.d);
        x3f.l(parcel, 6, this.e);
        x3f.l(parcel, 7, this.f);
        x3f.l(parcel, 8, this.h);
        x3f.l(parcel, 9, this.n);
        x3f.l(parcel, 10, this.r);
        boolean z = this.s;
        x3f.q(parcel, 11, 4);
        parcel.writeInt(z ? 1 : 0);
        x3f.l(parcel, 12, this.w);
        x3f.s(parcel, r);
    }
}
