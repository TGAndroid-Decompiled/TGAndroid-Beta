package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class l7d extends c4 {
    public static final Parcelable.Creator<l7d> CREATOR = new qy6((byte) 21);
    public final String a;

    public l7d(String str) {
        str.getClass();
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = a1f.r(parcel, 20293);
        a1f.l(parcel, 1, this.a);
        a1f.s(parcel, r);
    }
}
