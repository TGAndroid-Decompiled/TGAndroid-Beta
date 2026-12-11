package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class mdd extends c4 {
    public static final Parcelable.Creator<mdd> CREATOR = new s27((byte) 21);
    public final String a;

    public mdd(String str) {
        str.getClass();
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = i7f.r(parcel, 20293);
        i7f.l(parcel, 1, this.a);
        i7f.s(parcel, r);
    }
}
