package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class j8d extends c4 {
    public static final Parcelable.Creator<j8d> CREATOR = new jz6((byte) 25);
    public final String a;

    public j8d(String str) {
        str.getClass();
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = m1f.r(parcel, 20293);
        m1f.l(parcel, 1, this.a);
        m1f.s(parcel, r);
    }
}
