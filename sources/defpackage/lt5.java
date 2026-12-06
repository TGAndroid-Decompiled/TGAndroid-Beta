package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class lt5 extends c4 {
    public static final Parcelable.Creator<lt5> CREATOR = new k41((byte) 22);
    public final Bundle a;

    public lt5(Bundle bundle) {
        bundle.getClass();
        this.a = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = u6f.r(parcel, 20293);
        u6f.b(parcel, 1, this.a);
        u6f.s(parcel, r);
    }
}
