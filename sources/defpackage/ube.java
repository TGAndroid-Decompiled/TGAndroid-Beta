package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ube extends c4 {
    public static final Parcelable.Creator<ube> CREATOR = new tbe((byte) 8);
    public final String a;

    public ube(String str) {
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.l(parcel, 2, this.a);
        u6f.s(parcel, r);
    }
}
