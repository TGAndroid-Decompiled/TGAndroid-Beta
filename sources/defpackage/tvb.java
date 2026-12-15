package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class tvb extends c4 {
    public static final Parcelable.Creator<tvb> CREATOR = new lxe((byte) 16);
    public String a;
    public String b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.l(parcel, 2, this.a);
        q9f.l(parcel, 3, this.b);
        q9f.s(parcel, r);
    }
}
