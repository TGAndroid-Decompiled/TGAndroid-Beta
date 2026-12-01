package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class k43 extends c4 {
    public static final Parcelable.Creator<k43> CREATOR = new s31((byte) 14);
    public final Bundle a;

    public k43(Bundle bundle) {
        bundle.getClass();
        this.a = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = u3f.r(parcel, 20293);
        u3f.b(parcel, 1, this.a);
        u3f.s(parcel, r);
    }
}
