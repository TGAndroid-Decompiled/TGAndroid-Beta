package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class p33 extends c4 {
    public static final Parcelable.Creator<p33> CREATOR = new h31((byte) 14);
    public final Bundle a;

    public p33(Bundle bundle) {
        bundle.getClass();
        this.a = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = u2f.r(parcel, 20293);
        u2f.b(parcel, 1, this.a);
        u2f.s(parcel, r);
    }
}
