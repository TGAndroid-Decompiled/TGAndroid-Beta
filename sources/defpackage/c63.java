package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class c63 extends c4 {
    public static final Parcelable.Creator<c63> CREATOR = new g61((byte) 12);
    public final String a;
    public final Bundle b;

    public c63(String str, Bundle bundle) {
        str.getClass();
        bundle.getClass();
        this.a = str;
        this.b = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = umf.r(parcel, 20293);
        umf.l(parcel, 1, this.a);
        umf.b(parcel, 2, this.b);
        umf.s(parcel, r);
    }
}
