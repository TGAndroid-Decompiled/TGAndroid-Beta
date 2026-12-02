package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ggd extends c4 {
    public static final Parcelable.Creator<ggd> CREATOR = new vkd((byte) 15);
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
        int r = w4f.r(parcel, 20293);
        w4f.l(parcel, 2, this.a);
        w4f.l(parcel, 3, this.b);
        w4f.l(parcel, 4, this.c);
        w4f.l(parcel, 5, this.d);
        w4f.l(parcel, 6, this.e);
        w4f.l(parcel, 7, this.f);
        w4f.l(parcel, 8, this.h);
        w4f.l(parcel, 9, this.n);
        w4f.l(parcel, 10, this.r);
        boolean z = this.s;
        w4f.q(parcel, 11, 4);
        parcel.writeInt(z ? 1 : 0);
        w4f.l(parcel, 12, this.w);
        w4f.s(parcel, r);
    }
}
