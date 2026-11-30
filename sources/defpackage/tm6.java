package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class tm6 extends c4 {
    public static final Parcelable.Creator<tm6> CREATOR = new w7e((byte) 22);
    public final String a;

    public tm6(String str) {
        r0f.i(str, "json must not be null");
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.l(parcel, 2, this.a);
        u2f.s(parcel, r);
    }
}
