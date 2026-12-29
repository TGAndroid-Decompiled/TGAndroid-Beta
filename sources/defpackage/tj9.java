package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class tj9 extends c4 {
    public static final Parcelable.Creator<tj9> CREATOR = new y47((byte) 17);
    public final Bundle a;
    public bu b;

    public tj9(Bundle bundle) {
        this.a = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.b(parcel, 2, this.a);
        n0i.s(parcel, r);
    }
}
