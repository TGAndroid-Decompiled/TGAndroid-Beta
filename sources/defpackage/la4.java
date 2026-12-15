package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class la4 extends c4 {
    public static final Parcelable.Creator<la4> CREATOR = new p41((byte) 17);
    public final Bundle a;

    public la4(Bundle bundle) {
        bundle.getClass();
        this.a = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = m9f.r(parcel, 20293);
        m9f.b(parcel, 1, this.a);
        m9f.s(parcel, r);
    }
}
