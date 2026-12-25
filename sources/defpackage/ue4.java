package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class ue4 extends c4 {
    public static final Parcelable.Creator<ue4> CREATOR = new e61((byte) 17);
    public final Bundle a;

    public ue4(Bundle bundle) {
        bundle.getClass();
        this.a = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = nlf.r(parcel, 20293);
        nlf.b(parcel, 1, this.a);
        nlf.s(parcel, r);
    }
}
