package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class sd4 extends c4 {
    public static final Parcelable.Creator<sd4> CREATOR = new g51((byte) 17);
    public final Bundle a;

    public sd4(Bundle bundle) {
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
