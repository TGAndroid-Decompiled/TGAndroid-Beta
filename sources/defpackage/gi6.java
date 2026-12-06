package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
public final class gi6 extends c4 implements kl9 {
    public static final Parcelable.Creator<gi6> CREATOR = new yhd((byte) 3);
    public final Status a;
    public final hi6 b;

    public gi6(Status status, hi6 hi6Var) {
        this.a = status;
        this.b = hi6Var;
    }

    @Override
    public final Status a() {
        return this.a;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.k(parcel, 1, this.a, i);
        u6f.k(parcel, 2, this.b, i);
        u6f.s(parcel, r);
    }
}
