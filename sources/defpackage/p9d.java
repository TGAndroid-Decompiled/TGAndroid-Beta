package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class p9d extends c4 {
    public static final Parcelable.Creator<p9d> CREATOR = new rz6((byte) 25);
    public final String a;

    public p9d(String str) {
        str.getClass();
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = u2f.r(parcel, 20293);
        u2f.l(parcel, 1, this.a);
        u2f.s(parcel, r);
    }
}
