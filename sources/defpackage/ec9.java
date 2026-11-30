package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class ec9 extends c4 {
    public static final Parcelable.Creator<ec9> CREATOR = new qy6((byte) 17);
    public final Bundle a;
    public ps b;

    public ec9(Bundle bundle) {
        this.a = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.b(parcel, 2, this.a);
        a1f.s(parcel, r);
    }
}
