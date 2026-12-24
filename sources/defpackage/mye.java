package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
public final class mye extends c4 implements vv9 {
    public static final Parcelable.Creator<mye> CREATOR = new gre((byte) 20);
    public final Status a;

    public mye(Status status) {
        this.a = status;
    }

    @Override
    public final Status a() {
        return this.a;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.k(parcel, 1, this.a, i);
        umf.s(parcel, r);
    }
}
