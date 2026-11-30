package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class ajd extends c4 {
    public static final Parcelable.Creator<ajd> CREATOR = new rid((byte) 4);
    public String a;
    public Bundle b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.l(parcel, 2, this.a);
        u2f.b(parcel, 3, this.b);
        u2f.s(parcel, r);
    }
}
