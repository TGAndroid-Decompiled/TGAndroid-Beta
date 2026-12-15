package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class qpd extends c4 {
    public static final Parcelable.Creator<qpd> CREATOR = new hpd((byte) 4);
    public String a;
    public Bundle b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.l(parcel, 2, this.a);
        q9f.b(parcel, 3, this.b);
        q9f.s(parcel, r);
    }
}
