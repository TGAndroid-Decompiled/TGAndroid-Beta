package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class q84 extends c4 {
    public static final Parcelable.Creator<q84> CREATOR = new g41((byte) 17);
    public final Bundle a;

    public q84(Bundle bundle) {
        bundle.getClass();
        this.a = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = m1f.r(parcel, 20293);
        m1f.b(parcel, 1, this.a);
        m1f.s(parcel, r);
    }
}
