package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class vi9 extends c4 {
    public static final Parcelable.Creator<vi9> CREATOR = new q37((byte) 17);
    public final Bundle a;
    public pt b;

    public vi9(Bundle bundle) {
        this.a = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.b(parcel, 2, this.a);
        m9f.s(parcel, r);
    }
}
