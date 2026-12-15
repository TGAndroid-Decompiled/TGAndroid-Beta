package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ap6 extends c4 {
    public static final Parcelable.Creator<ap6> CREATOR = new hxe((byte) 10);
    public String a;
    public bp6 b;
    public w1c c;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.l(parcel, 2, this.a);
        m9f.k(parcel, 3, this.b, i);
        m9f.k(parcel, 5, this.c, i);
        m9f.s(parcel, r);
    }
}
