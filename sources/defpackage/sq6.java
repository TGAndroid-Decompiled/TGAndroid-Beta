package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
public final class sq6 extends c4 implements qv9 {
    public static final Parcelable.Creator<sq6> CREATOR = new zgf((byte) 3);
    public final Status a;
    public final tq6 b;

    public sq6(Status status, tq6 tq6Var) {
        this.a = status;
        this.b = tq6Var;
    }

    @Override
    public final Status a() {
        return this.a;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.k(parcel, 1, this.a, i);
        g6h.k(parcel, 2, this.b, i);
        g6h.s(parcel, r);
    }
}
