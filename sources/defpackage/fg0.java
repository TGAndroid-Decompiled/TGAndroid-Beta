package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class fg0 extends c4 {
    public static final Parcelable.Creator<fg0> CREATOR = new hxe((byte) 15);
    public String a;
    public String b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.l(parcel, 2, this.a);
        m9f.l(parcel, 3, this.b);
        m9f.s(parcel, r);
    }
}
