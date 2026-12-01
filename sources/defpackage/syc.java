package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class syc extends c4 {
    public static final Parcelable.Creator<syc> CREATOR = new kaf((byte) 9);
    public String a;
    public String b;
    public rwb c;
    public ufc d;
    public ufc e;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.l(parcel, 2, this.a);
        x3f.l(parcel, 3, this.b);
        x3f.k(parcel, 4, this.c, i);
        x3f.k(parcel, 5, this.d, i);
        x3f.k(parcel, 6, this.e, i);
        x3f.s(parcel, r);
    }
}
