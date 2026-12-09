package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
public final class lj6 extends c4 implements em9 {
    public static final Parcelable.Creator<lj6> CREATOR = new rid((byte) 3);
    public final Status a;
    public final mj6 b;

    public lj6(Status status, mj6 mj6Var) {
        this.a = status;
        this.b = mj6Var;
    }

    @Override
    public final Status a() {
        return this.a;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.k(parcel, 1, this.a, i);
        r7f.k(parcel, 2, this.b, i);
        r7f.s(parcel, r);
    }
}
