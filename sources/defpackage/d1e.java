package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class d1e extends c4 {
    public static final Parcelable.Creator<d1e> CREATOR = new u0e((byte) 4);
    public String a;
    public Bundle b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.l(parcel, 2, this.a);
        nlf.b(parcel, 3, this.b);
        nlf.s(parcel, r);
    }
}
