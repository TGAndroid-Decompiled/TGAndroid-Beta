package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class s94 extends c4 {
    public static final Parcelable.Creator<s94> CREATOR = new k41((byte) 17);
    public final Bundle a;

    public s94(Bundle bundle) {
        bundle.getClass();
        this.a = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = u6f.r(parcel, 20293);
        u6f.b(parcel, 1, this.a);
        u6f.s(parcel, r);
    }
}
