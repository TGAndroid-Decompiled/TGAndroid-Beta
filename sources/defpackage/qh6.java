package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
public final class qh6 extends c4 implements tj9 {
    public static final Parcelable.Creator<qh6> CREATOR = new egd((byte) 3);
    public final Status a;
    public final rh6 b;

    public qh6(Status status, rh6 rh6Var) {
        this.a = status;
        this.b = rh6Var;
    }

    @Override
    public final Status a() {
        return this.a;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.k(parcel, 1, this.a, i);
        w4f.k(parcel, 2, this.b, i);
        w4f.s(parcel, r);
    }
}
