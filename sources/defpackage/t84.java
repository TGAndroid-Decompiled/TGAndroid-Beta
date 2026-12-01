package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class t84 extends c4 {
    public static final Parcelable.Creator<t84> CREATOR = new s31((byte) 17);
    public final Bundle a;

    public t84(Bundle bundle) {
        bundle.getClass();
        this.a = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = y3f.r(parcel, 20293);
        y3f.b(parcel, 1, this.a);
        y3f.s(parcel, r);
    }
}
