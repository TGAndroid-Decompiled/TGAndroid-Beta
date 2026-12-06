package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class nic extends c4 {
    public static final Parcelable.Creator<nic> CREATOR = new tue((byte) 29);
    public String a;
    public String b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.l(parcel, 2, this.a);
        u6f.l(parcel, 3, this.b);
        u6f.s(parcel, r);
    }
}
