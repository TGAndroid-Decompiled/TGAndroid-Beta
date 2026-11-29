package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class mob extends c4 {
    public static final Parcelable.Creator<mob> CREATOR = new rpe((byte) 16);
    public String a;
    public String b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.l(parcel, 2, this.a);
        m1f.l(parcel, 3, this.b);
        m1f.s(parcel, r);
    }
}
