package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class l53 extends c4 {
    public static final Parcelable.Creator<l53> CREATOR = new p41((byte) 14);
    public final Bundle a;

    public l53(Bundle bundle) {
        bundle.getClass();
        this.a = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = i7f.r(parcel, 20293);
        i7f.b(parcel, 1, this.a);
        i7f.s(parcel, r);
    }
}
