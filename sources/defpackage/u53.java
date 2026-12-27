package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class u53 extends c4 {
    public static final Parcelable.Creator<u53> CREATOR = new a61((byte) 12);
    public final String a;
    public final Bundle b;

    public u53(String str, Bundle bundle) {
        str.getClass();
        bundle.getClass();
        this.a = str;
        this.b = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = g6h.r(parcel, 20293);
        g6h.l(parcel, 1, this.a);
        g6h.b(parcel, 2, this.b);
        g6h.s(parcel, r);
    }
}
