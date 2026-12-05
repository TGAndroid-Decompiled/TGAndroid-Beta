package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class sm6 extends c4 {
    public static final Parcelable.Creator<sm6> CREATOR = new oue((byte) 10);
    public String a;
    public tm6 b;
    public czb c;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.l(parcel, 2, this.a);
        q6f.k(parcel, 3, this.b, i);
        q6f.k(parcel, 5, this.c, i);
        q6f.s(parcel, r);
    }
}
