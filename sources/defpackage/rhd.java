package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class rhd extends c4 {
    public static final Parcelable.Creator<rhd> CREATOR = new kmd((byte) 13);
    public final String a;

    public rhd(String str) {
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.l(parcel, 2, this.a);
        q6f.s(parcel, r);
    }
}
