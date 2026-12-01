package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class efd extends c4 {
    public static final Parcelable.Creator<efd> CREATOR = new vjd((byte) 13);
    public final String a;

    public efd(String str) {
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.l(parcel, 2, this.a);
        y3f.s(parcel, r);
    }
}
