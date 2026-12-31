package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
public final class ph6 extends e4 implements qi9 {
    public static final Parcelable.Creator<ph6> CREATOR = new pig((byte) 3);
    public final Status a;
    public final qh6 b;

    public ph6(Status status, qh6 qh6Var) {
        this.a = status;
        this.b = qh6Var;
    }

    @Override
    public final Status a() {
        return this.a;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.k(parcel, 1, this.a, i);
        o8i.k(parcel, 2, this.b, i);
        o8i.s(parcel, r);
    }
}
