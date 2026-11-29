package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
public final class of6 extends c4 implements ch9 {
    public static final Parcelable.Creator<of6> CREATOR = new vcd((byte) 3);
    public final Status a;
    public final pf6 b;

    public of6(Status status, pf6 pf6Var) {
        this.a = status;
        this.b = pf6Var;
    }

    @Override
    public final Status a() {
        return this.a;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.k(parcel, 1, this.a, i);
        m1f.k(parcel, 2, this.b, i);
        m1f.s(parcel, r);
    }
}
