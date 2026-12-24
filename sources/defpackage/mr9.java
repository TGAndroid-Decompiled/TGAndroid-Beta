package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class mr9 extends c4 {
    public static final Parcelable.Creator<mr9> CREATOR = new wa7((byte) 17);
    public final Bundle a;
    public ru b;

    public mr9(Bundle bundle) {
        this.a = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.b(parcel, 2, this.a);
        umf.s(parcel, r);
    }
}
