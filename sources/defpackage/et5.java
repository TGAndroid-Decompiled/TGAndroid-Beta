package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class et5 extends c4 {
    public static final Parcelable.Creator<et5> CREATOR = new f41((byte) 22);
    public final Bundle a;

    public et5(Bundle bundle) {
        bundle.getClass();
        this.a = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = q6f.r(parcel, 20293);
        q6f.b(parcel, 1, this.a);
        q6f.s(parcel, r);
    }
}
