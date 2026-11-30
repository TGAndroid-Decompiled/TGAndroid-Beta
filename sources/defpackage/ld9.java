package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class ld9 extends c4 {
    public static final Parcelable.Creator<ld9> CREATOR = new rz6((byte) 17);
    public final Bundle a;
    public ps b;

    public ld9(Bundle bundle) {
        this.a = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.b(parcel, 2, this.a);
        u2f.s(parcel, r);
    }
}
