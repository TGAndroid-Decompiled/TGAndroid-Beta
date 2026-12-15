package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class ma4 extends c4 {
    public static final Parcelable.Creator<ma4> CREATOR = new p41((byte) 17);
    public final Bundle a;

    public ma4(Bundle bundle) {
        bundle.getClass();
        this.a = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = q9f.r(parcel, 20293);
        q9f.b(parcel, 1, this.a);
        q9f.s(parcel, r);
    }
}
