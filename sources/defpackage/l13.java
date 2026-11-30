package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class l13 extends c4 {
    public static final Parcelable.Creator<l13> CREATOR = new h31((byte) 12);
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
        int r = a1f.r(parcel, 20293);
        a1f.l(parcel, 1, this.a);
        a1f.b(parcel, 2, this.b);
        a1f.s(parcel, r);
    }
}
