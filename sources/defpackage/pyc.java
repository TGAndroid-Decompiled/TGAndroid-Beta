package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class pyc extends c4 {
    public static final Parcelable.Creator<pyc> CREATOR = new haf((byte) 9);
    public String a;
    public String b;
    public owb c;
    public rfc d;
    public rfc e;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.l(parcel, 2, this.a);
        u3f.l(parcel, 3, this.b);
        u3f.k(parcel, 4, this.c, i);
        u3f.k(parcel, 5, this.d, i);
        u3f.k(parcel, 6, this.e, i);
        u3f.s(parcel, r);
    }
}
