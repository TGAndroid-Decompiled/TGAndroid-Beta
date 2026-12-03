package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class ff9 extends c4 {
    public static final Parcelable.Creator<ff9> CREATOR = new i17((byte) 17);
    public final Bundle a;
    public bt b;

    public ff9(Bundle bundle) {
        this.a = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.b(parcel, 2, this.a);
        v4f.s(parcel, r);
    }
}
