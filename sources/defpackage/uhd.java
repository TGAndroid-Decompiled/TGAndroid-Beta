package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class uhd extends c4 {
    public static final Parcelable.Creator<uhd> CREATOR = new lhd((byte) 4);
    public String a;
    public Bundle b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.l(parcel, 2, this.a);
        m1f.b(parcel, 3, this.b);
        m1f.s(parcel, r);
    }
}
