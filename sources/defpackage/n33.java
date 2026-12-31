package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class n33 extends e4 {
    public static final Parcelable.Creator<n33> CREATOR = new m41((byte) 14);
    public final Bundle a;

    public n33(Bundle bundle) {
        bundle.getClass();
        this.a = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = o8i.r(parcel, 20293);
        o8i.b(parcel, 1, this.a);
        o8i.s(parcel, r);
    }
}
