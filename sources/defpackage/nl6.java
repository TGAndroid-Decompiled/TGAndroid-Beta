package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class nl6 extends c4 {
    public static final Parcelable.Creator<nl6> CREATOR = new zre((byte) 10);
    public String a;
    public ol6 b;
    public rwb c;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.l(parcel, 2, this.a);
        x3f.k(parcel, 3, this.b, i);
        x3f.k(parcel, 5, this.c, i);
        x3f.s(parcel, r);
    }
}
