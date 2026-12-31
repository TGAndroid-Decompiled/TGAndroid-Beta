package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class is5 extends e4 {
    public static final Parcelable.Creator<is5> CREATOR = new m41((byte) 22);
    public final Bundle a;

    public is5(Bundle bundle) {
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
