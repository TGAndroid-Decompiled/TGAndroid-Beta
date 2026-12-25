package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class k16 extends c4 {
    public static final Parcelable.Creator<k16> CREATOR = new e61((byte) 22);
    public final Bundle a;

    public k16(Bundle bundle) {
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
