package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class aae extends c4 {
    public static final Parcelable.Creator<aae> CREATOR = new z9e((byte) 8);
    public final String a;

    public aae(String str) {
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.l(parcel, 2, this.a);
        w4f.s(parcel, r);
    }
}
