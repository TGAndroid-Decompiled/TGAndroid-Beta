package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class e7g extends c4 {
    public static final Parcelable.Creator<e7g> CREATOR = new sbg((byte) 13);
    public final String a;

    public e7g(String str) {
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.l(parcel, 2, this.a);
        wwh.s(parcel, r);
    }
}
