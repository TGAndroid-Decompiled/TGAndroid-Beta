package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class rbd extends c4 {
    public static final Parcelable.Creator<rbd> CREATOR = new i17((byte) 25);
    public final String a;

    public rbd(String str) {
        str.getClass();
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = v4f.r(parcel, 20293);
        v4f.l(parcel, 1, this.a);
        v4f.s(parcel, r);
    }
}
