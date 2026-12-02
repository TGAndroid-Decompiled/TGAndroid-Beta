package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class gf9 extends c4 {
    public static final Parcelable.Creator<gf9> CREATOR = new j17((byte) 17);
    public final Bundle a;
    public bt b;

    public gf9(Bundle bundle) {
        this.a = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.b(parcel, 2, this.a);
        w4f.s(parcel, r);
    }
}
