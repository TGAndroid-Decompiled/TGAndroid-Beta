package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class mv5 extends c4 {
    public static final Parcelable.Creator<mv5> CREATOR = new p41((byte) 22);
    public final Bundle a;

    public mv5(Bundle bundle) {
        bundle.getClass();
        this.a = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = o9f.r(parcel, 20293);
        o9f.b(parcel, 1, this.a);
        o9f.s(parcel, r);
    }
}
