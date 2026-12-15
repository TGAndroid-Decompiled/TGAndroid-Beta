package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class mee extends c4 {
    public static final Parcelable.Creator<mee> CREATOR = new lee((byte) 8);
    public final String a;

    public mee(String str) {
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.l(parcel, 2, this.a);
        q9f.s(parcel, r);
    }
}
