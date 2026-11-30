package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class e6e extends c4 {
    public static final Parcelable.Creator<e6e> CREATOR = new d6e((byte) 8);
    public final String a;

    public e6e(String str) {
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.l(parcel, 2, this.a);
        a1f.s(parcel, r);
    }
}
