package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class c73 extends c4 {
    public static final Parcelable.Creator<c73> CREATOR = new g51((byte) 14);
    public final Bundle a;

    public c73(Bundle bundle) {
        bundle.getClass();
        this.a = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = hkf.r(parcel, 20293);
        hkf.b(parcel, 1, this.a);
        hkf.s(parcel, r);
    }
}
