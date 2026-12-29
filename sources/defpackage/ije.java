package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ije extends c4 {
    public static final Parcelable.Creator<ije> CREATOR = new mnh((byte) 16);
    public String a;
    public String b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.l(parcel, 2, this.a);
        n0i.l(parcel, 3, this.b);
        n0i.s(parcel, r);
    }
}
