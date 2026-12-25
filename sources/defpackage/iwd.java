package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class iwd extends c4 {
    public static final Parcelable.Creator<iwd> CREATOR = new u0e((byte) 13);
    public final String a;

    public iwd(String str) {
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.l(parcel, 2, this.a);
        nlf.s(parcel, r);
    }
}
