package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class ab4 extends c4 {
    public static final Parcelable.Creator<ab4> CREATOR = new x41((byte) 17);
    public final Bundle a;

    public ab4(Bundle bundle) {
        bundle.getClass();
        this.a = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = wwh.r(parcel, 20293);
        wwh.b(parcel, 1, this.a);
        wwh.s(parcel, r);
    }
}
