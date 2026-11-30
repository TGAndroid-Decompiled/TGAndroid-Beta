package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class d16 extends c4 {
    public static final Parcelable.Creator<d16> CREATOR = new opd((byte) 22);
    public String a;
    public String b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.l(parcel, 2, this.a);
        u2f.l(parcel, 3, this.b);
        u2f.s(parcel, r);
    }
}
