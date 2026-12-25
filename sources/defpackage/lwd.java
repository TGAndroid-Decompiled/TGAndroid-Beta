package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class lwd extends c4 {
    public static final Parcelable.Creator<lwd> CREATOR = new u0e((byte) 15);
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
        int r = nlf.r(parcel, 20293);
        nlf.l(parcel, 2, this.a);
        nlf.l(parcel, 3, this.b);
        nlf.l(parcel, 4, this.c);
        nlf.l(parcel, 5, this.d);
        nlf.l(parcel, 6, this.e);
        nlf.l(parcel, 7, this.f);
        nlf.l(parcel, 8, this.h);
        nlf.l(parcel, 9, this.n);
        nlf.l(parcel, 10, this.r);
        boolean z = this.s;
        nlf.q(parcel, 11, 4);
        parcel.writeInt(z ? 1 : 0);
        nlf.l(parcel, 12, this.w);
        nlf.s(parcel, r);
    }
}
