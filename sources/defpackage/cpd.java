package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class cpd extends c4 {
    public static final Parcelable.Creator<cpd> CREATOR = new tod((byte) 4);
    public String a;
    public Bundle b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.l(parcel, 2, this.a);
        c9f.b(parcel, 3, this.b);
        c9f.s(parcel, r);
    }
}
