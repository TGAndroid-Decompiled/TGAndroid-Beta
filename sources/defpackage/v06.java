package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class v06 extends c4 {
    public static final Parcelable.Creator<v06> CREATOR = new iod((byte) 22);
    public String a;
    public String b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.l(parcel, 2, this.a);
        m1f.l(parcel, 3, this.b);
        m1f.s(parcel, r);
    }
}
