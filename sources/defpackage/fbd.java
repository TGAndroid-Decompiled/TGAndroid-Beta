package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class fbd extends c4 {
    public static final Parcelable.Creator<fbd> CREATOR = new i17((byte) 21);
    public final String a;

    public fbd(String str) {
        str.getClass();
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = v4f.r(parcel, 20293);
        v4f.l(parcel, 1, this.a);
        v4f.s(parcel, r);
    }
}
