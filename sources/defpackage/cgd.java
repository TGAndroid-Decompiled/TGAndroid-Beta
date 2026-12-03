package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class cgd extends c4 {
    public static final Parcelable.Creator<cgd> CREATOR = new ukd((byte) 13);
    public final String a;

    public cgd(String str) {
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.l(parcel, 2, this.a);
        v4f.s(parcel, r);
    }
}
