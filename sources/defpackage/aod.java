package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class aod extends c4 {
    public static final Parcelable.Creator<aod> CREATOR = new psd((byte) 15);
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
        int r = ucf.r(parcel, 20293);
        ucf.l(parcel, 2, this.a);
        ucf.l(parcel, 3, this.b);
        ucf.l(parcel, 4, this.c);
        ucf.l(parcel, 5, this.d);
        ucf.l(parcel, 6, this.e);
        ucf.l(parcel, 7, this.f);
        ucf.l(parcel, 8, this.h);
        ucf.l(parcel, 9, this.n);
        ucf.l(parcel, 10, this.r);
        boolean z = this.s;
        ucf.q(parcel, 11, 4);
        parcel.writeInt(z ? 1 : 0);
        ucf.l(parcel, 12, this.w);
        ucf.s(parcel, r);
    }
}
