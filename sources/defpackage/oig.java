package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class oig extends e4 {
    public static final Parcelable.Creator<oig> CREATOR = new bng((byte) 13);
    public final String a;

    public oig(String str) {
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.l(parcel, 2, this.a);
        o8i.s(parcel, r);
    }
}
