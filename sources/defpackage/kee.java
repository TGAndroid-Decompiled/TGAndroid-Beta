package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class kee extends c4 {
    public static final Parcelable.Creator<kee> CREATOR = new jee((byte) 8);
    public final String a;

    public kee(String str) {
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.l(parcel, 2, this.a);
        o9f.s(parcel, r);
    }
}
