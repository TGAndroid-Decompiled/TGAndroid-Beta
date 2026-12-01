package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class u84 extends c4 {
    public static final Parcelable.Creator<u84> CREATOR = new s31((byte) 17);
    public final Bundle a;

    public u84(Bundle bundle) {
        bundle.getClass();
        this.a = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = x3f.r(parcel, 20293);
        x3f.b(parcel, 1, this.a);
        x3f.s(parcel, r);
    }
}
