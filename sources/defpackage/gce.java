package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class gce extends c4 {
    public static final Parcelable.Creator<gce> CREATOR = new fce((byte) 8);
    public final String a;

    public gce(String str) {
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.l(parcel, 2, this.a);
        i7f.s(parcel, r);
    }
}
