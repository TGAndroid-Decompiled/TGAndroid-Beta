package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class rf0 extends c4 {
    public static final Parcelable.Creator<rf0> CREATOR = new yse((byte) 2);
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String h;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.l(parcel, 2, this.a);
        v4f.l(parcel, 3, this.b);
        v4f.l(parcel, 4, this.c);
        v4f.l(parcel, 5, this.d);
        v4f.l(parcel, 6, this.e);
        v4f.l(parcel, 7, this.f);
        v4f.l(parcel, 8, this.h);
        v4f.s(parcel, r);
    }
}
