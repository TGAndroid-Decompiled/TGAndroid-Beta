package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class gdd extends c4 {
    public static final Parcelable.Creator<gdd> CREATOR = new u17((byte) 25);
    public final String a;

    public gdd(String str) {
        str.getClass();
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = q6f.r(parcel, 20293);
        q6f.l(parcel, 1, this.a);
        q6f.s(parcel, r);
    }
}
