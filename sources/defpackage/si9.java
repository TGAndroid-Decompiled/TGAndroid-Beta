package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class si9 extends c4 {
    public static final Parcelable.Creator<si9> CREATOR = new n37((byte) 17);
    public final Bundle a;
    public pt b;

    public si9(Bundle bundle) {
        this.a = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.b(parcel, 2, this.a);
        c9f.s(parcel, r);
    }
}
