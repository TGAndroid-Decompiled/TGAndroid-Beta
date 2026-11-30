package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class dwc extends c4 {
    public static final Parcelable.Creator<dwc> CREATOR = new q7f((byte) 9);
    public String a;
    public String b;
    public fub c;
    public idc d;
    public idc e;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.l(parcel, 2, this.a);
        a1f.l(parcel, 3, this.b);
        a1f.k(parcel, 4, this.c, i);
        a1f.k(parcel, 5, this.d, i);
        a1f.k(parcel, 6, this.e, i);
        a1f.s(parcel, r);
    }
}
