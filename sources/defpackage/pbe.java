package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class pbe extends c4 {
    public static final Parcelable.Creator<pbe> CREATOR = new obe((byte) 8);
    public final String a;

    public pbe(String str) {
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.l(parcel, 2, this.a);
        q6f.s(parcel, r);
    }
}
