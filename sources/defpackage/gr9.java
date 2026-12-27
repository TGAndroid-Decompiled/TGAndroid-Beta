package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class gr9 extends c4 {
    public static final Parcelable.Creator<gr9> CREATOR = new oa7((byte) 17);
    public final Bundle a;
    public pu b;

    public gr9(Bundle bundle) {
        this.a = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.b(parcel, 2, this.a);
        g6h.s(parcel, r);
    }
}
