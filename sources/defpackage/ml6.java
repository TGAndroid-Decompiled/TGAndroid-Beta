package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ml6 extends c4 {
    public static final Parcelable.Creator<ml6> CREATOR = new wre((byte) 10);
    public String a;
    public nl6 b;
    public owb c;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.l(parcel, 2, this.a);
        u3f.k(parcel, 3, this.b, i);
        u3f.k(parcel, 5, this.c, i);
        u3f.s(parcel, r);
    }
}
