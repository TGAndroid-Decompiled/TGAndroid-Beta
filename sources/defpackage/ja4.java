package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class ja4 extends c4 {
    public static final Parcelable.Creator<ja4> CREATOR = new p41((byte) 17);
    public final Bundle a;

    public ja4(Bundle bundle) {
        bundle.getClass();
        this.a = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = c9f.r(parcel, 20293);
        c9f.b(parcel, 1, this.a);
        c9f.s(parcel, r);
    }
}
