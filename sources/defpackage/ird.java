package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ird extends c4 {
    public static final Parcelable.Creator<ird> CREATOR = new ha7((byte) 21);
    public final String a;

    public ird(String str) {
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
