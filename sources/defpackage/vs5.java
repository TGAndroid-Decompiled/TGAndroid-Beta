package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class vs5 extends c4 {
    public static final Parcelable.Creator<vs5> CREATOR = new e41((byte) 22);
    public final Bundle a;

    public vs5(Bundle bundle) {
        bundle.getClass();
        this.a = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = v4f.r(parcel, 20293);
        v4f.b(parcel, 1, this.a);
        v4f.s(parcel, r);
    }
}
