package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class aed extends c4 {
    public static final Parcelable.Creator<aed> CREATOR = new rid((byte) 13);
    public final String a;

    public aed(String str) {
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.l(parcel, 2, this.a);
        u2f.s(parcel, r);
    }
}
