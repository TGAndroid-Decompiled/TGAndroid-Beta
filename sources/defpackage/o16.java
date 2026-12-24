package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class o16 extends c4 {
    public static final Parcelable.Creator<o16> CREATOR = new g61((byte) 22);
    public final Bundle a;

    public o16(Bundle bundle) {
        bundle.getClass();
        this.a = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = umf.r(parcel, 20293);
        umf.b(parcel, 1, this.a);
        umf.s(parcel, r);
    }
}
