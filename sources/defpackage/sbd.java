package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class sbd extends c4 {
    public static final Parcelable.Creator<sbd> CREATOR = new j17((byte) 25);
    public final String a;

    public sbd(String str) {
        str.getClass();
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = w4f.r(parcel, 20293);
        w4f.l(parcel, 1, this.a);
        w4f.s(parcel, r);
    }
}
