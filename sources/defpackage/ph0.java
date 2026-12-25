package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ph0 extends c4 {
    public static final Parcelable.Creator<ph0> CREATOR = new w8f((byte) 2);
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String h;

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
        nlf.s(parcel, r);
    }
}
