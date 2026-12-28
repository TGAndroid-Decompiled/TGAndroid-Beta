package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class bi9 extends c4 {
    public static final Parcelable.Creator<bi9> CREATOR = new r37((byte) 17);
    public final Bundle a;
    public bu b;

    public bi9(Bundle bundle) {
        this.a = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.b(parcel, 2, this.a);
        wwh.s(parcel, r);
    }
}
