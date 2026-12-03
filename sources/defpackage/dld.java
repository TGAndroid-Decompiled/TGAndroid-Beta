package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class dld extends c4 {
    public static final Parcelable.Creator<dld> CREATOR = new ukd((byte) 4);
    public String a;
    public Bundle b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.l(parcel, 2, this.a);
        v4f.b(parcel, 3, this.b);
        v4f.s(parcel, r);
    }
}
