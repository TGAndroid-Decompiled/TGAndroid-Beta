package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
public final class gk6 extends c4 implements an9 {
    public static final Parcelable.Creator<gk6> CREATOR = new dkd((byte) 3);
    public final Status a;
    public final hk6 b;

    public gk6(Status status, hk6 hk6Var) {
        this.a = status;
        this.b = hk6Var;
    }

    @Override
    public final Status a() {
        return this.a;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.k(parcel, 1, this.a, i);
        c9f.k(parcel, 2, this.b, i);
        c9f.s(parcel, r);
    }
}
