package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class d53 extends c4 {
    public static final Parcelable.Creator<d53> CREATOR = new f41((byte) 14);
    public final Bundle a;

    public d53(Bundle bundle) {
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
