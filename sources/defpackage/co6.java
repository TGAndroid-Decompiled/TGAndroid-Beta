package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class co6 extends c4 {
    public static final Parcelable.Creator<co6> CREATOR = new eve((byte) 10);
    public String a;
    public do6 b;
    public yzb c;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.l(parcel, 2, this.a);
        i7f.k(parcel, 3, this.b, i);
        i7f.k(parcel, 5, this.c, i);
        i7f.s(parcel, r);
    }
}
