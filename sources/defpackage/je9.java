package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class je9 extends e4 {
    public static final Parcelable.Creator<je9> CREATOR = new a17((byte) 17);
    public final Bundle a;
    public cu b;

    public je9(Bundle bundle) {
        this.a = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.b(parcel, 2, this.a);
        o8i.s(parcel, r);
    }
}
