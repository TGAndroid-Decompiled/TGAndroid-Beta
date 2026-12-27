package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class g16 extends c4 {
    public static final Parcelable.Creator<g16> CREATOR = new a61((byte) 22);
    public final Bundle a;

    public g16(Bundle bundle) {
        bundle.getClass();
        this.a = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = g6h.r(parcel, 20293);
        g6h.b(parcel, 1, this.a);
        g6h.s(parcel, r);
    }
}
