package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class deg extends e4 {
    public static final Parcelable.Creator<deg> CREATOR = new a17((byte) 25);
    public final String a;

    public deg(String str) {
        str.getClass();
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = o8i.r(parcel, 20293);
        o8i.l(parcel, 1, this.a);
        o8i.s(parcel, r);
    }
}
