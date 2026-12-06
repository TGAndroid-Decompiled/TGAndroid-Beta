package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class mdd extends c4 {
    public static final Parcelable.Creator<mdd> CREATOR = new a27((byte) 25);
    public final String a;

    public mdd(String str) {
        str.getClass();
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = u6f.r(parcel, 20293);
        u6f.l(parcel, 1, this.a);
        u6f.s(parcel, r);
    }
}
