package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class idc extends c4 {
    public static final Parcelable.Creator<idc> CREATOR = new fpe((byte) 29);
    public String a;
    public String b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.l(parcel, 2, this.a);
        a1f.l(parcel, 3, this.b);
        a1f.s(parcel, r);
    }
}
