package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class pkd extends c4 {
    public static final Parcelable.Creator<pkd> CREATOR = new hpd((byte) 13);
    public final String a;

    public pkd(String str) {
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.l(parcel, 2, this.a);
        q9f.s(parcel, r);
    }
}
