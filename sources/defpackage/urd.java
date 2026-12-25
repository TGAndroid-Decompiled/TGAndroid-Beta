package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class urd extends c4 {
    public static final Parcelable.Creator<urd> CREATOR = new ha7((byte) 25);
    public final String a;

    public urd(String str) {
        str.getClass();
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = nlf.r(parcel, 20293);
        nlf.l(parcel, 1, this.a);
        nlf.s(parcel, r);
    }
}
