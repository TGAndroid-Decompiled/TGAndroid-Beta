package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class c53 extends c4 {
    public static final Parcelable.Creator<c53> CREATOR = new y41((byte) 14);
    public final Bundle a;

    public c53(Bundle bundle) {
        bundle.getClass();
        this.a = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = n0i.r(parcel, 20293);
        n0i.b(parcel, 1, this.a);
        n0i.s(parcel, r);
    }
}
