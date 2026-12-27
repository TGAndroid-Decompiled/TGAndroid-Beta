package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class tlf extends c4 {
    public static final Parcelable.Creator<tlf> CREATOR = new klf((byte) 4);
    public String a;
    public Bundle b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.l(parcel, 2, this.a);
        g6h.b(parcel, 3, this.b);
        g6h.s(parcel, r);
    }
}
