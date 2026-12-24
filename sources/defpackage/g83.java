package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class g83 extends c4 {
    public static final Parcelable.Creator<g83> CREATOR = new g61((byte) 14);
    public final Bundle a;

    public g83(Bundle bundle) {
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
