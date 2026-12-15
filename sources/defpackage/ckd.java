package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ckd extends c4 {
    public static final Parcelable.Creator<ckd> CREATOR = new tod((byte) 13);
    public final String a;

    public ckd(String str) {
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.l(parcel, 2, this.a);
        c9f.s(parcel, r);
    }
}
