package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class lkd extends c4 {
    public static final Parcelable.Creator<lkd> CREATOR = new dpd((byte) 13);
    public final String a;

    public lkd(String str) {
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.l(parcel, 2, this.a);
        m9f.s(parcel, r);
    }
}
