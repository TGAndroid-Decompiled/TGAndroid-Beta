package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class l13 extends e4 {
    public static final Parcelable.Creator<l13> CREATOR = new m41((byte) 12);
    public final String a;
    public final Bundle b;

    public l13(String str, Bundle bundle) {
        str.getClass();
        bundle.getClass();
        this.a = str;
        this.b = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = o8i.r(parcel, 20293);
        o8i.l(parcel, 1, this.a);
        o8i.b(parcel, 2, this.b);
        o8i.s(parcel, r);
    }
}
