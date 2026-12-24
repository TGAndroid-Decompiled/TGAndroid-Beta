package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class m2e extends c4 {
    public static final Parcelable.Creator<m2e> CREATOR = new d2e((byte) 4);
    public String a;
    public Bundle b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.l(parcel, 2, this.a);
        umf.b(parcel, 3, this.b);
        umf.s(parcel, r);
    }
}
