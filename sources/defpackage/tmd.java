package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class tmd extends c4 {
    public static final Parcelable.Creator<tmd> CREATOR = new kmd((byte) 4);
    public String a;
    public Bundle b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.l(parcel, 2, this.a);
        q6f.b(parcel, 3, this.b);
        q6f.s(parcel, r);
    }
}
