package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class ekd extends c4 {
    public static final Parcelable.Creator<ekd> CREATOR = new vjd((byte) 4);
    public String a;
    public Bundle b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.l(parcel, 2, this.a);
        y3f.b(parcel, 3, this.b);
        y3f.s(parcel, r);
    }
}
