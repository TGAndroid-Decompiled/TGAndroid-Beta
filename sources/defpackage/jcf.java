package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class jcf extends c4 {
    public static final Parcelable.Creator<jcf> CREATOR = new oa7((byte) 25);
    public final String a;

    public jcf(String str) {
        str.getClass();
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = g6h.r(parcel, 20293);
        g6h.l(parcel, 1, this.a);
        g6h.s(parcel, r);
    }
}
